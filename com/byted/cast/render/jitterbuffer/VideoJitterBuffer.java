package com.byted.cast.render.jitterbuffer;

import com.GlobalProxyLancet;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.render.utils.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ConcurrentSkipListMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class VideoJitterBuffer {
    public AudioJitterBuffer audioJitterBuffer;
    public boolean isRenderClockRunning;
    public Thread mDecodeThread;
    public Object mSyncLock = new Object();
    public ConcurrentSkipListMap<Long, byte[]> mJitterBuffer = new ConcurrentSkipListMap<>();
    public ConcurrentSkipListMap<Long, Long> mLatencyList = new ConcurrentSkipListMap<>();
    public int mJitterPrefetchTime = 100;
    public JITTER_MODE mJitterMode = JITTER_MODE.QUALITY_STATIC_MODE;
    public JITTER_STATE mJitterState = JITTER_STATE.PREFETCH;
    public JitterBufferListener mCallback = null;
    public volatile long mStartPlaybackSystemTime = 0;
    public long mFirstRenderPacketPts = 0;
    public volatile long mLatestDecodePacketPts = 0;
    public long mFirstPacketArrivalTime = 0;
    public long mLastDecodePacketPts = 0;
    public long mDroppedNanos = 0;
    public volatile boolean isRunning = true;
    public boolean useVideoDelay = false;
    public boolean isActionCamera = false;
    public int delayFrame = 0;
    public int normalFrame = 0;
    public boolean underRunStart = false;
    public int underRunTimes = 0;
    public long underRunCount = 0;
    public long underRunStartTs = 0;
    public long periodCount = 1;
    public Runnable mDecodeTask = new Runnable() { // from class: X.1Be8
        @Override // java.lang.Runnable
        public final void run() {
            this.a.lambda$new$0();
        }
    };

    public enum JITTER_MODE {
        LOW_LATENCY_MODE,
        QUALITY_DYNAMIC_MODE,
        QUALITY_STATIC_MODE
    }

    /* loaded from: classes42.dex */
    public enum JITTER_STATE {
        PREFETCH,
        PROCESS
    }

    public void start() {
        Logger.i("VideoJitterBuffer", "start");
        this.isRunning = true;
        TransmitThread transmitThread = new TransmitThread(this.mDecodeTask, "VideoDecodeThread");
        this.mDecodeThread = transmitThread;
        ThreadMethodProxy.start(transmitThread);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        ThreadMethodProxy.setPriority(ThreadMethodProxy.currentThread(), 10);
        while (this.isRunning) {
            if (this.mJitterState == JITTER_STATE.PREFETCH) {
                doPrefetch();
            } else {
                doProcess();
            }
        }
        Logger.i("VideoJitterBuffer", "Decode Thread Exit");
    }

    private void reset() {
        Logger.i("VideoJitterBuffer", "reset");
        this.mJitterMode = JITTER_MODE.QUALITY_STATIC_MODE;
        this.mJitterPrefetchTime = 100;
        this.mCallback = null;
        this.mJitterState = JITTER_STATE.PREFETCH;
        this.mJitterBuffer.clear();
        this.isRenderClockRunning = false;
        this.mStartPlaybackSystemTime = 0L;
        this.mFirstRenderPacketPts = 0L;
        this.mLatestDecodePacketPts = 0L;
        this.mFirstPacketArrivalTime = 0L;
        this.audioJitterBuffer = null;
        this.periodCount = 1L;
        this.underRunStart = false;
        this.normalFrame = 0;
        this.delayFrame = 0;
        this.underRunTimes = 0;
        this.underRunCount = 0;
        this.mLatencyList.clear();
    }

    public void stop() {
        Logger.i("VideoJitterBuffer", "stop");
        this.isRunning = false;
        synchronized (this.mSyncLock) {
            this.mSyncLock.notify();
        }
        try {
            ThreadMethodProxy.join(this.mDecodeThread);
        } catch (Exception e) {
            e.printStackTrace();
        }
        reset();
    }

    private void doPrefetch() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doPrefetch start...mJitterMode=");
        sb.append(this.mJitterMode.name());
        Logger.i("VideoJitterBuffer", StringBuilderCache.release(sb));
        synchronized (this.mSyncLock) {
            try {
                this.mSyncLock.wait(100L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            if (this.mJitterBuffer.isEmpty()) {
                return;
            }
            if (this.mJitterMode != JITTER_MODE.LOW_LATENCY_MODE) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("doPrefetch mJitterPrefetchTime=");
                sb2.append(this.mJitterPrefetchTime);
                Logger.i("VideoJitterBuffer", StringBuilderCache.release(sb2));
                Thread.sleep(this.mJitterPrefetchTime);
            }
            Logger.i("VideoJitterBuffer", "doPrefetch finished...");
            this.mJitterState = JITTER_STATE.PROCESS;
        }
    }

    private void doProcess() {
        if (this.mJitterBuffer.isEmpty()) {
            synchronized (this.mSyncLock) {
                try {
                    this.mSyncLock.wait(100L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            return;
        }
        try {
            this.mLatestDecodePacketPts = this.mJitterBuffer.firstKey().longValue();
            byte[] value = this.mJitterBuffer.pollFirstEntry().getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Dequeue Packet Pts=");
            sb.append(this.mLatestDecodePacketPts);
            sb.append(" queueSize=");
            sb.append(this.mJitterBuffer.size());
            Logger.d("VideoJitterBuffer", StringBuilderCache.release(sb));
            JitterBufferListener jitterBufferListener = this.mCallback;
            if (jitterBufferListener != null) {
                jitterBufferListener.onAVSmoothOutput(value, this.mLatestDecodePacketPts / 1000);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void notifyAudioDelayChanged() {
        long currentAudioDelayMs;
        AudioJitterBuffer audioJitterBuffer = this.audioJitterBuffer;
        if (audioJitterBuffer != null) {
            currentAudioDelayMs = audioJitterBuffer.getCurrentAudioDelayMs();
            if (currentAudioDelayMs != Long.MAX_VALUE) {
                currentAudioDelayMs *= 1000000;
            }
        } else {
            currentAudioDelayMs = Long.MAX_VALUE;
        }
        if (this.mStartPlaybackSystemTime != 0 && currentAudioDelayMs != Long.MAX_VALUE) {
            long j = this.mStartPlaybackSystemTime - this.mFirstPacketArrivalTime;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notifyAudioDelayChanged before mStartPlaybackSystemTime=");
            sb.append(this.mStartPlaybackSystemTime);
            sb.append(" audioDelay=");
            sb.append(j);
            Logger.i("VideoJitterBuffer", StringBuilderCache.release(sb));
            this.mStartPlaybackSystemTime = this.mFirstPacketArrivalTime + currentAudioDelayMs;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("notifyAudioDelayChanged after mStartPlaybackSystemTime=");
            sb2.append(this.mStartPlaybackSystemTime);
            sb2.append(" audioDelay=");
            sb2.append(currentAudioDelayMs);
            Logger.i("VideoJitterBuffer", StringBuilderCache.release(sb2));
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("notifyAudioDelayChanged skip mStartPlaybackSystemTime=");
        sb3.append(this.mStartPlaybackSystemTime);
        sb3.append(" audioDelay=");
        sb3.append(currentAudioDelayMs);
        Logger.i("VideoJitterBuffer", StringBuilderCache.release(sb3));
    }

    public void setAudioJitterBuffer(AudioJitterBuffer audioJitterBuffer) {
        this.audioJitterBuffer = audioJitterBuffer;
    }

    public void setIsActionCamera(boolean z) {
        this.isActionCamera = z;
    }

    public void setUseVideoDelay(boolean z) {
        this.useVideoDelay = z;
    }

    public VideoJitterBuffer setJitterCallback(JitterBufferListener jitterBufferListener) {
        Logger.i("VideoJitterBuffer", "setJitterCallback");
        this.mCallback = jitterBufferListener;
        return this;
    }

    public VideoJitterBuffer setJitterDelay(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setJitterDelay delay=");
        sb.append(i);
        Logger.i("VideoJitterBuffer", StringBuilderCache.release(sb));
        if (i >= 0 && i <= 1000) {
            this.mJitterPrefetchTime = i;
        }
        return this;
    }

    public VideoJitterBuffer setJitterMode(JITTER_MODE jitter_mode) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setJitterMode mode=");
        sb.append(jitter_mode.name());
        Logger.i("VideoJitterBuffer", StringBuilderCache.release(sb));
        this.mJitterMode = jitter_mode;
        return this;
    }

    private void countRenderStatus(long j) throws JSONException {
        if (this.periodCount * 60 * 1000000000 > System.nanoTime() - this.mStartPlaybackSystemTime) {
            if (j >= 0) {
                this.normalFrame++;
                if (this.underRunStart) {
                    this.underRunStart = false;
                    this.underRunTimes++;
                    this.underRunCount += System.currentTimeMillis() - this.underRunStartTs;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("countRenderStatus EARLY...delay=");
                sb.append(j);
                sb.append(" underRunStart=");
                sb.append(this.underRunStart);
                sb.append(" underRunTimes=");
                sb.append(this.underRunTimes);
                sb.append(" underRunCount=");
                sb.append(this.underRunCount);
                sb.append(" normalFrame=");
                sb.append(this.normalFrame);
                Logger.d("VideoJitterBuffer", StringBuilderCache.release(sb));
                return;
            }
            this.delayFrame++;
            if (!this.underRunStart) {
                this.underRunStart = true;
                this.underRunStartTs = System.currentTimeMillis();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("countRenderStatus DELAY...delay=");
            sb2.append(j);
            sb2.append(" underRunStart=");
            sb2.append(this.underRunStart);
            sb2.append(" underRunTimes=");
            sb2.append(this.underRunTimes);
            sb2.append(" underRunCount=");
            sb2.append(this.underRunCount);
            sb2.append(" delayFrame=");
            sb2.append(this.delayFrame);
            Logger.d("VideoJitterBuffer", StringBuilderCache.release(sb2));
            return;
        }
        if (this.underRunStart) {
            this.underRunStart = false;
            this.underRunTimes++;
            this.underRunCount += System.currentTimeMillis() - this.underRunStartTs;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("countRenderStatus: underRunTimes=");
        sb3.append(this.underRunTimes);
        sb3.append(" underRunCount=");
        sb3.append(this.underRunCount);
        sb3.append(" delayFrame=");
        sb3.append(this.delayFrame);
        sb3.append(" normalFrame=");
        sb3.append(this.normalFrame);
        sb3.append(" curTime=");
        sb3.append(System.currentTimeMillis());
        Logger.i("VideoJitterBuffer", StringBuilderCache.release(sb3));
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("underRunTimes", this.underRunTimes);
            jSONObject.put("underRunCount", this.underRunCount);
            jSONObject.put("delayFrame", this.delayFrame);
            jSONObject.put("normalFrame", this.normalFrame);
            jSONObject.put("periodCount", this.periodCount);
            CastMonitor.getInstance().sendCustomEvent("ByteLink", "VideoPlayBackStatus", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.periodCount++;
        this.normalFrame = 0;
        this.delayFrame = 0;
        this.underRunTimes = 0;
        this.underRunCount = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0163 A[PHI: r1
      0x0163: PHI (r1v6 long) = (r1v5 long), (r1v8 long) binds: [B:35:0x015f, B:12:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long doRender(long r14) {
        /*
            Method dump skipped, instructions count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byted.cast.render.jitterbuffer.VideoJitterBuffer.doRender(long):long");
    }

    public void append(byte[] bArr, long j) {
        if (j == 0) {
            Logger.i("VideoJitterBuffer", "append set codec info packet pts");
            j = this.mLatestDecodePacketPts + 1;
        } else if (this.mFirstPacketArrivalTime == 0) {
            this.mFirstPacketArrivalTime = System.nanoTime();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("append mFirstPacketArrivalTime=");
            sb.append(this.mFirstPacketArrivalTime);
            Logger.i("VideoJitterBuffer", StringBuilderCache.release(sb));
        }
        if (j <= this.mLatestDecodePacketPts && this.mJitterMode != JITTER_MODE.LOW_LATENCY_MODE) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Drop packet pts=");
            sb2.append(j);
            sb2.append(" queueSize=");
            sb2.append(this.mJitterBuffer.size());
            Logger.i("VideoJitterBuffer", StringBuilderCache.release(sb2));
        } else {
            while (this.mJitterBuffer.containsKey(Long.valueOf(j))) {
                j++;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Append Packet Pts=");
            sb3.append(j);
            sb3.append(" queueSize=");
            sb3.append(this.mJitterBuffer.size());
            sb3.append(" now=");
            sb3.append(jCurrentTimeMillis);
            Logger.d("VideoJitterBuffer", StringBuilderCache.release(sb3));
            this.mJitterBuffer.put(Long.valueOf(j), bArr);
            this.mLatencyList.put(Long.valueOf(j), Long.valueOf(jCurrentTimeMillis));
            synchronized (this.mSyncLock) {
                this.mSyncLock.notify();
            }
        }
        Thread.yield();
    }
}
