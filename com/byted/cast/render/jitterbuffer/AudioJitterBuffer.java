package com.byted.cast.render.jitterbuffer;

import com.GlobalProxyLancet;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.render.utils.Logger;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ConcurrentSkipListMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class AudioJitterBuffer {
    public Thread mPlaybackThread;
    public VideoJitterBuffer videoJitterBuffer;
    public final Object mSyncLock = new Object();
    public ConcurrentSkipListMap<Long, byte[]> mJitterBuffer = new ConcurrentSkipListMap<>();
    public JITTER_MODE mJitterMode = JITTER_MODE.QUALITY_STATIC_MODE;
    public JITTER_STATE mJitterState = JITTER_STATE.PREFETCH;
    public int mJitterPrefetchSize = 5;
    public JitterBufferListener mCallback = null;
    public volatile long mOriginalStartPlaybackSystemTimeMs = 0;
    public volatile long mTunedStartPlaybackSystemTimeMs = 0;
    public long mFirstOutputPacketTimeRtp = 0;
    public volatile long mLatestOutputPacketPtsRtp = -1;
    public int mPacketPlayTimeMs = 0;
    public int mPerPacketRtpLen = 1024;
    public int mSampleRate = 48000;
    public int mChannelSize = 0;
    public int mSampleSize = 0;
    public int denominator = -1;
    public long firstPacketPts = 0;
    public volatile boolean isRunning = true;
    public boolean mIsRtpTimeStamp = false;
    public long underRunStart = 0;
    public long underRunCount = 0;
    public long underRunTimes = 0;
    public int lateCount = 0;
    public int lostCount = 0;
    public int okCount = 0;
    public int periodCount = 1;
    public Runnable mPlaybackTask = new Runnable() { // from class: X.1Be7
        @Override // java.lang.Runnable
        public final void run() throws JSONException {
            this.a.lambda$new$0();
        }
    };
    public long mFirstDirtyPtsMs = 0;
    public long mPreRtpTs = 0;
    public long mPreSysTs = 0;
    public long mSR_StartPts = 0;
    public long mSR_StartSysTs = 0;
    public long mSR_CurMinDelta = Long.MAX_VALUE;
    public long mSR_Counter = 0;

    public enum COUNT_ELEMENT {
        UNDER_RUN,
        PACKET_LOST,
        PACKET_LATE,
        PACKET_OK
    }

    public enum JITTER_MODE {
        LOW_LATENCY_MODE,
        QUALITY_DYNAMIC_MODE,
        QUALITY_STATIC_MODE,
        BYPASS_QUEUE_MODE
    }

    /* loaded from: classes42.dex */
    public enum JITTER_STATE {
        PREFETCH,
        PROCESS
    }

    public void start() {
        Logger.i("AudioJitterBuffer", "start");
        this.isRunning = true;
        TransmitThread transmitThread = new TransmitThread(this.mPlaybackTask, "AudioPlaybackThread");
        this.mPlaybackThread = transmitThread;
        ThreadMethodProxy.setPriority(transmitThread, 10);
        ThreadMethodProxy.start(this.mPlaybackThread);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() throws JSONException {
        ThreadMethodProxy.setPriority(ThreadMethodProxy.currentThread(), 10);
        while (this.isRunning) {
            if (this.mJitterState == JITTER_STATE.PREFETCH) {
                doPrefetch();
            } else {
                doProcess();
            }
        }
        Logger.i("AudioJitterBuffer", "Playback Thread Exit");
    }

    public void stop() {
        Logger.i("AudioJitterBuffer", "stop");
        this.isRunning = false;
        synchronized (this.mSyncLock) {
            this.mSyncLock.notify();
        }
        try {
            ThreadMethodProxy.join(this.mPlaybackThread);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        reset();
    }

    private void reset() {
        Logger.i("AudioJitterBuffer", "reset");
        this.mJitterMode = JITTER_MODE.QUALITY_STATIC_MODE;
        this.mJitterPrefetchSize = 5;
        this.mCallback = null;
        this.mJitterState = JITTER_STATE.PREFETCH;
        this.mJitterBuffer.clear();
        this.mOriginalStartPlaybackSystemTimeMs = 0L;
        this.mTunedStartPlaybackSystemTimeMs = 0L;
        this.mFirstOutputPacketTimeRtp = 0L;
        this.mLatestOutputPacketPtsRtp = -1L;
        this.mPacketPlayTimeMs = 0;
        this.mPerPacketRtpLen = 1024;
        this.mSampleRate = 48000;
        this.mChannelSize = 0;
        this.mSampleSize = 0;
        this.mFirstDirtyPtsMs = 0L;
        this.videoJitterBuffer = null;
        this.mSR_StartPts = 0L;
        this.mSR_StartSysTs = 0L;
        this.mSR_CurMinDelta = Long.MAX_VALUE;
        this.mSR_Counter = 0L;
        this.firstPacketPts = 0L;
        this.mIsRtpTimeStamp = false;
        this.periodCount = 1;
        this.underRunStart = 0L;
        this.underRunCount = 0L;
        this.underRunTimes = 0L;
        this.lateCount = 0;
        this.lostCount = 0;
        this.okCount = 0;
    }

    public long getCurrentAudioDelayMs() {
        if (this.mOriginalStartPlaybackSystemTimeMs != 0) {
            long j = (((this.mJitterPrefetchSize * this.mPerPacketRtpLen) * 1000) / this.mSampleRate) + (this.mTunedStartPlaybackSystemTimeMs - this.mOriginalStartPlaybackSystemTimeMs);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getCurrentAudioDelay delay=");
            sb.append(j);
            sb.append(" mJitterPrefetchSize=");
            sb.append(this.mJitterPrefetchSize);
            sb.append(" clockDelta=");
            sb.append((this.mTunedStartPlaybackSystemTimeMs - this.mOriginalStartPlaybackSystemTimeMs) * 1000000);
            Logger.i("AudioJitterBuffer", StringBuilderCache.release(sb));
            return j;
        }
        Logger.i("AudioJitterBuffer", "getCurrentAudioDelay delay=Long.MAX_VALUE");
        return Long.MAX_VALUE;
    }

    private void doPrefetch() {
        if (this.mJitterBuffer.size() <= this.mJitterPrefetchSize) {
            synchronized (this.mSyncLock) {
                try {
                    this.mSyncLock.wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                if (this.mJitterBuffer.size() == this.mJitterPrefetchSize) {
                    this.mCallback.onAudioReadyToPlay();
                }
            }
            return;
        }
        this.mJitterState = JITTER_STATE.PROCESS;
        this.mOriginalStartPlaybackSystemTimeMs = System.currentTimeMillis();
        this.mTunedStartPlaybackSystemTimeMs = this.mOriginalStartPlaybackSystemTimeMs;
        long jLongValue = this.mJitterBuffer.firstKey().longValue();
        this.mFirstOutputPacketTimeRtp = jLongValue;
        this.mLatestOutputPacketPtsRtp = jLongValue;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Prefetch Finished. QueueSize=");
        sb.append(this.mJitterBuffer.size());
        sb.append(" mOriginalStartPlaybackSystemTime=");
        sb.append(this.mOriginalStartPlaybackSystemTimeMs);
        sb.append(" mTunedStartPlaybackSystemTime=");
        sb.append(this.mTunedStartPlaybackSystemTimeMs);
        sb.append(" mFirstOutputPacketTime=");
        sb.append(this.mFirstOutputPacketTimeRtp);
        Logger.i("AudioJitterBuffer", StringBuilderCache.release(sb));
        VideoJitterBuffer videoJitterBuffer = this.videoJitterBuffer;
        if (videoJitterBuffer != null) {
            videoJitterBuffer.notifyAudioDelayChanged();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Output first packet pts=");
        sb2.append(this.mLatestOutputPacketPtsRtp);
        Logger.i("AudioJitterBuffer", StringBuilderCache.release(sb2));
        this.mCallback.onAVSmoothOutput(this.mJitterBuffer.pollFirstEntry().getValue(), this.mLatestOutputPacketPtsRtp);
    }

    private long underRunCheck() throws JSONException {
        long jCalculatePacketDelayRtp = calculatePacketDelayRtp(this.mLatestOutputPacketPtsRtp) + this.mPerPacketRtpLen;
        if (jCalculatePacketDelayRtp < 0) {
            countRenderStatus(COUNT_ELEMENT.UNDER_RUN, this.mLatestOutputPacketPtsRtp);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("underRunCheck[");
            sb.append(this.mJitterMode.name());
            sb.append("]: underRunTime=");
            sb.append(jCalculatePacketDelayRtp);
            Logger.d("AudioJitterBuffer", StringBuilderCache.release(sb));
            if (this.mJitterMode == JITTER_MODE.QUALITY_DYNAMIC_MODE) {
                int i = this.mJitterPrefetchSize;
                if ((this.mPerPacketRtpLen * i) + jCalculatePacketDelayRtp < 0 && i < 100) {
                    this.mJitterPrefetchSize = i + 10;
                    this.mOriginalStartPlaybackSystemTimeMs += ((this.mPerPacketRtpLen * 10) * 1000) / this.mSampleRate;
                    this.mTunedStartPlaybackSystemTimeMs += ((this.mPerPacketRtpLen * 10) * 1000) / this.mSampleRate;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("underRunCheck[");
                    sb2.append(this.mJitterMode.name());
                    sb2.append("]: reset mOriginalStartPlaybackSystemTime=");
                    sb2.append(this.mOriginalStartPlaybackSystemTimeMs);
                    sb2.append(" mTunedStartPlaybackSystemTime=");
                    sb2.append(this.mTunedStartPlaybackSystemTimeMs);
                    Logger.d("AudioJitterBuffer", StringBuilderCache.release(sb2));
                    VideoJitterBuffer videoJitterBuffer = this.videoJitterBuffer;
                    if (videoJitterBuffer != null) {
                        videoJitterBuffer.notifyAudioDelayChanged();
                    }
                }
            }
        }
        return jCalculatePacketDelayRtp;
    }

    private void doProcess() throws JSONException {
        if (this.mJitterBuffer.isEmpty()) {
            underRunCheck();
            synchronized (this.mSyncLock) {
                try {
                    this.mSyncLock.wait(this.mPacketPlayTimeMs);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            return;
        }
        long jLongValue = this.mJitterBuffer.firstKey().longValue();
        if (this.mJitterMode == JITTER_MODE.BYPASS_QUEUE_MODE) {
            if (this.mJitterBuffer.size() <= this.mJitterPrefetchSize + 10) {
                countRenderStatus(COUNT_ELEMENT.PACKET_OK, jLongValue);
                this.mLatestOutputPacketPtsRtp = jLongValue;
                this.mCallback.onAVSmoothOutput(this.mJitterBuffer.pollFirstEntry().getValue(), this.mLatestOutputPacketPtsRtp);
                return;
            }
            while (this.mJitterBuffer.size() > this.mJitterPrefetchSize) {
                countRenderStatus(COUNT_ELEMENT.PACKET_LATE, jLongValue);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Drop packet pts=");
                sb.append(jLongValue);
                Logger.w("AudioJitterBuffer", StringBuilderCache.release(sb));
                this.mLatestOutputPacketPtsRtp = jLongValue;
                this.mJitterBuffer.pollFirstEntry();
                jLongValue = this.mJitterBuffer.firstKey().longValue();
            }
            return;
        }
        long jCalculatePacketDelayRtp = calculatePacketDelayRtp(jLongValue);
        if (jCalculatePacketDelayRtp >= 0) {
            long j = jLongValue - this.mLatestOutputPacketPtsRtp;
            int i = this.mPerPacketRtpLen;
            if (j == i) {
                countRenderStatus(COUNT_ELEMENT.PACKET_OK, jLongValue);
                this.mLatestOutputPacketPtsRtp = jLongValue;
                this.mCallback.onAVSmoothOutput(this.mJitterBuffer.pollFirstEntry().getValue(), this.mLatestOutputPacketPtsRtp);
                return;
            }
            if (jCalculatePacketDelayRtp > i) {
                long jUnderRunCheck = underRunCheck();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Missing and wait pts=");
                sb2.append(this.mLatestOutputPacketPtsRtp + this.mPerPacketRtpLen);
                sb2.append(" to pts=");
                sb2.append(jLongValue - this.mPerPacketRtpLen);
                sb2.append(" availableBufferTime=");
                sb2.append(jUnderRunCheck);
                Logger.d("AudioJitterBuffer", StringBuilderCache.release(sb2));
                synchronized (this.mSyncLock) {
                    try {
                        this.mSyncLock.wait(this.mPacketPlayTimeMs);
                    } catch (InterruptedException e2) {
                        e2.printStackTrace();
                    }
                }
                return;
            }
            countRenderStatus(COUNT_ELEMENT.PACKET_LOST, jLongValue);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Missing and drop Rtp time from pts=");
            sb3.append(this.mLatestOutputPacketPtsRtp + this.mPerPacketRtpLen);
            sb3.append(" to pts=");
            sb3.append(jLongValue - this.mPerPacketRtpLen);
            Logger.i("AudioJitterBuffer", StringBuilderCache.release(sb3));
            this.mLatestOutputPacketPtsRtp = jLongValue;
            this.mCallback.onAVSmoothOutput(this.mJitterBuffer.pollFirstEntry().getValue(), this.mLatestOutputPacketPtsRtp);
            return;
        }
        countRenderStatus(COUNT_ELEMENT.PACKET_LATE, jLongValue);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("Late packet pts=");
        sb4.append(jLongValue);
        sb4.append(" delayTimeRtp=");
        sb4.append(jCalculatePacketDelayRtp);
        Logger.w("AudioJitterBuffer", StringBuilderCache.release(sb4));
        if (jLongValue > this.mLatestOutputPacketPtsRtp) {
            this.mLatestOutputPacketPtsRtp = jLongValue;
        }
        this.mJitterBuffer.pollFirstEntry();
    }

    public void setVideoJitterBuffer(VideoJitterBuffer videoJitterBuffer) {
        this.videoJitterBuffer = videoJitterBuffer;
    }

    public AudioJitterBuffer setJitterCallback(JitterBufferListener jitterBufferListener) {
        Logger.i("AudioJitterBuffer", "setJitterCallback");
        this.mCallback = jitterBufferListener;
        return this;
    }

    private long calculatePacketDelayRtp(long j) {
        return j - (this.mFirstOutputPacketTimeRtp + (((System.currentTimeMillis() - this.mTunedStartPlaybackSystemTimeMs) * this.mSampleRate) / 1000));
    }

    public long convertToRtpTimestamp(long j) {
        long j2 = this.mFirstDirtyPtsMs;
        int i = this.mSampleRate;
        long j3 = ((((j - j2) * i) / 1000) / 1024) * 1024;
        long j4 = (((((j - j2) + 10) * i) / 1000) / 1024) * 1024;
        if (j3 <= j4) {
            j3 = j4;
        }
        long j5 = this.mPreRtpTs;
        int i2 = this.mPerPacketRtpLen;
        if (j3 != i2 + j5 && j - this.mPreSysTs < (this.mPacketPlayTimeMs * 2) - 10) {
            j3 = i2 + j5;
        }
        this.mPreRtpTs = j3;
        this.mPreSysTs = j;
        return j3;
    }

    public AudioJitterBuffer setJitterMode(JITTER_MODE jitter_mode) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setJitterMode mode=");
        sb.append(jitter_mode.name());
        Logger.i("AudioJitterBuffer", StringBuilderCache.release(sb));
        this.mJitterMode = jitter_mode;
        if (jitter_mode == JITTER_MODE.LOW_LATENCY_MODE) {
            this.mJitterPrefetchSize = 1;
        }
        return this;
    }

    public AudioJitterBuffer setJitterPrefetchSize(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setJitterPrefetchSize size=");
        sb.append(i);
        Logger.i("AudioJitterBuffer", StringBuilderCache.release(sb));
        if (i >= 1 && i <= 100) {
            this.mJitterPrefetchSize = i;
        } else {
            this.mJitterPrefetchSize = 5;
        }
        if (this.mJitterMode == JITTER_MODE.LOW_LATENCY_MODE) {
            this.mJitterPrefetchSize = 1;
        }
        return this;
    }

    public void set_audio_ntp_base(long j) {
        long j2;
        long j3 = this.mSR_Counter + 1;
        this.mSR_Counter = j3;
        if (j3 % 100 == 0) {
            if (this.mSR_StartPts == 0) {
                this.mSR_StartPts = j;
                this.mSR_StartSysTs = System.currentTimeMillis();
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - this.mSR_StartSysTs;
            if (this.mIsRtpTimeStamp) {
                j2 = ((j - this.mSR_StartPts) * 1000) / this.mSampleRate;
            } else {
                j2 = j - this.mSR_StartPts;
            }
            long j4 = jCurrentTimeMillis - j2;
            if (this.mSR_CurMinDelta > j4) {
                this.mSR_CurMinDelta = j4;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set_audio_ntp_base: receiveDelta=");
            sb.append(jCurrentTimeMillis);
            sb.append(" sendDelta=");
            sb.append(j2);
            sb.append(" curDeviation=");
            sb.append(j4);
            sb.append(" mSR_CurMinDelta=");
            sb.append(this.mSR_CurMinDelta);
            sb.append(" mSR_Counter=");
            sb.append(this.mSR_Counter);
            Logger.i("AudioJitterBuffer", StringBuilderCache.release(sb));
            if (this.mSR_Counter % ImSdkSlowDbOpCostLimitSettings.DEFAULT != 0) {
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("set_audio_ntp_base adjust before original=");
            sb2.append(this.mOriginalStartPlaybackSystemTimeMs);
            sb2.append(" tuned=");
            sb2.append(this.mTunedStartPlaybackSystemTimeMs);
            Logger.i("AudioJitterBuffer", StringBuilderCache.release(sb2));
            this.mTunedStartPlaybackSystemTimeMs = this.mOriginalStartPlaybackSystemTimeMs + this.mSR_CurMinDelta;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("set_audio_ntp_base adjust after original=");
            sb3.append(this.mOriginalStartPlaybackSystemTimeMs);
            sb3.append(" tuned=");
            sb3.append(this.mTunedStartPlaybackSystemTimeMs);
            sb3.append(" delta=");
            sb3.append(this.mSR_CurMinDelta);
            Logger.i("AudioJitterBuffer", StringBuilderCache.release(sb3));
            this.mSR_CurMinDelta = Long.MAX_VALUE;
            VideoJitterBuffer videoJitterBuffer = this.videoJitterBuffer;
            if (videoJitterBuffer == null) {
                return;
            }
            videoJitterBuffer.notifyAudioDelayChanged();
        }
    }

    public void append(byte[] bArr, long j) {
        long jConvertToRtpTimestamp;
        int i;
        if (this.mJitterMode == JITTER_MODE.BYPASS_QUEUE_MODE) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Append packet timestamp=");
            sb.append(j);
            sb.append(" queueSize=");
            sb.append(this.mJitterBuffer.size());
            sb.append(" mLatestOutputPacketPts=");
            sb.append(this.mLatestOutputPacketPtsRtp);
            sb.append(" length=");
            sb.append(bArr.length);
            Logger.d("AudioJitterBuffer", StringBuilderCache.release(sb));
            this.mJitterBuffer.put(Long.valueOf(j), bArr);
            synchronized (this.mSyncLock) {
                this.mSyncLock.notify();
            }
        } else {
            long j2 = this.firstPacketPts;
            if (j2 == 0) {
                this.firstPacketPts = j;
                return;
            }
            if (this.denominator == -1) {
                if (j - j2 > 5000) {
                    i = 1000;
                } else {
                    i = 1;
                }
                this.denominator = i;
            }
            long j3 = j / this.denominator;
            if (this.mPerPacketRtpLen == 0) {
                int length = bArr.length / (this.mChannelSize * this.mSampleSize);
                this.mPerPacketRtpLen = length;
                this.mPacketPlayTimeMs = (length * 1000) / this.mSampleRate;
                this.mFirstDirtyPtsMs = j3;
                VideoJitterBuffer videoJitterBuffer = this.videoJitterBuffer;
                if (videoJitterBuffer != null) {
                    videoJitterBuffer.notifyAudioDelayChanged();
                }
                if (j3 % this.mPerPacketRtpLen == 0 && j3 < r3 * 5) {
                    this.mIsRtpTimeStamp = true;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Append first mPacketDurationLen=");
                sb2.append(this.mPerPacketRtpLen);
                sb2.append(" mPacketPlayTimeMs=");
                sb2.append(this.mPacketPlayTimeMs);
                sb2.append(" mFirstDirtyPtsMs=");
                sb2.append(this.mFirstDirtyPtsMs);
                sb2.append(" mIsRtpTimeStamp=");
                sb2.append(this.mIsRtpTimeStamp);
                Logger.i("AudioJitterBuffer", StringBuilderCache.release(sb2));
            }
            set_audio_ntp_base(j3);
            if (this.mIsRtpTimeStamp) {
                jConvertToRtpTimestamp = j3;
            } else {
                jConvertToRtpTimestamp = convertToRtpTimestamp(j3);
            }
            if (jConvertToRtpTimestamp > this.mLatestOutputPacketPtsRtp && !this.mJitterBuffer.containsKey(Long.valueOf(jConvertToRtpTimestamp))) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Append packet timestamp=");
                sb3.append(j3);
                sb3.append(" rtp=");
                sb3.append(jConvertToRtpTimestamp);
                sb3.append(" queueSize=");
                sb3.append(this.mJitterBuffer.size());
                sb3.append(" mLatestOutputPacketPts=");
                sb3.append(this.mLatestOutputPacketPtsRtp);
                sb3.append(" length=");
                sb3.append(bArr.length);
                Logger.d("AudioJitterBuffer", StringBuilderCache.release(sb3));
                this.mJitterBuffer.put(Long.valueOf(jConvertToRtpTimestamp), bArr);
                synchronized (this.mSyncLock) {
                    this.mSyncLock.notify();
                }
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("Drop packet timestamp=");
                sb4.append(j3);
                sb4.append(" rtp=");
                sb4.append(jConvertToRtpTimestamp);
                sb4.append(" queueSize=");
                sb4.append(this.mJitterBuffer.size());
                Logger.i("AudioJitterBuffer", StringBuilderCache.release(sb4));
            }
        }
        Thread.yield();
    }

    private void countRenderStatus(COUNT_ELEMENT count_element, long j) throws JSONException {
        if (this.periodCount * 60 * this.mSampleRate > this.mLatestOutputPacketPtsRtp - this.mFirstOutputPacketTimeRtp) {
            if (count_element == COUNT_ELEMENT.UNDER_RUN) {
                if (this.underRunStart == 0) {
                    this.underRunStart = this.mLatestOutputPacketPtsRtp;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("countRenderStatus UNDER_RUN...val=");
                sb.append(j);
                sb.append(" underRunStart=");
                sb.append(this.underRunStart);
                Logger.d("AudioJitterBuffer", StringBuilderCache.release(sb));
                return;
            }
            if (count_element == COUNT_ELEMENT.PACKET_LOST) {
                this.okCount++;
                if (this.underRunStart == 0) {
                    this.underRunStart = this.mLatestOutputPacketPtsRtp;
                }
                this.underRunTimes++;
                this.underRunCount += (j - this.underRunStart) - this.mPerPacketRtpLen;
                this.underRunStart = 0L;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("countRenderStatus PACKET_LOST...val=");
                sb2.append(j);
                sb2.append(" underRunCount=");
                sb2.append(this.underRunCount);
                sb2.append(" underRunTimes=");
                sb2.append(this.underRunTimes);
                Logger.d("AudioJitterBuffer", StringBuilderCache.release(sb2));
                return;
            }
            if (count_element == COUNT_ELEMENT.PACKET_OK) {
                this.okCount++;
                long j2 = this.underRunStart;
                if (j2 != 0) {
                    this.underRunTimes++;
                    this.underRunCount += (j - j2) - this.mPerPacketRtpLen;
                    this.underRunStart = 0L;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("countRenderStatus PACKET_OK...val=");
                sb3.append(j);
                sb3.append(" underRunCount=");
                sb3.append(this.underRunCount);
                sb3.append(" underRunTimes=");
                sb3.append(this.underRunTimes);
                sb3.append(" okCount=");
                sb3.append(this.okCount);
                sb3.append(" lateCount=");
                sb3.append(this.lateCount);
                Logger.d("AudioJitterBuffer", StringBuilderCache.release(sb3));
                return;
            }
            if (count_element != COUNT_ELEMENT.PACKET_LATE) {
                return;
            }
            this.lateCount++;
            if (this.underRunStart == 0) {
                this.underRunStart = this.mLatestOutputPacketPtsRtp;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("countRenderStatus PACKET_LATE...val=");
            sb4.append(j);
            sb4.append(" underRunStart=");
            sb4.append(this.underRunStart);
            sb4.append(" lateCount=");
            sb4.append(this.lateCount);
            Logger.d("AudioJitterBuffer", StringBuilderCache.release(sb4));
            return;
        }
        long j3 = this.underRunStart;
        if (j3 != 0) {
            long j4 = (((this.periodCount * 60) * this.mSampleRate) - j3) - this.mPerPacketRtpLen;
            this.underRunCount += j4;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("countRenderStatus extra...extraUnderRun=");
            sb5.append(j4);
            sb5.append(" underRunCount=");
            sb5.append(this.underRunCount);
            Logger.d("AudioJitterBuffer", StringBuilderCache.release(sb5));
        }
        this.lostCount = ((int) (this.underRunCount / this.mPerPacketRtpLen)) - this.lateCount;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("countRenderStatus: underRunTimes=");
        sb6.append(this.underRunTimes);
        sb6.append(" underRunCount=");
        sb6.append(this.underRunCount);
        sb6.append(" lateCount=");
        sb6.append(this.lateCount);
        sb6.append(" lostCount=");
        sb6.append(this.lostCount);
        sb6.append(" okCount=");
        sb6.append(this.okCount);
        sb6.append(" periodCount=");
        sb6.append(this.periodCount);
        sb6.append(" curTime=");
        sb6.append(System.currentTimeMillis());
        Logger.i("AudioJitterBuffer", StringBuilderCache.release(sb6));
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("underRunTimes", this.underRunTimes);
            jSONObject.put("underRunCount", this.underRunCount);
            jSONObject.put("lateCount", this.lateCount);
            jSONObject.put("lostCount", this.lostCount);
            jSONObject.put("okCount", this.okCount);
            jSONObject.put("periodCount", this.periodCount);
            CastMonitor.getInstance().sendCustomEvent("ByteLink", "AudioPlayBackStatus", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.periodCount++;
        this.okCount = 0;
        this.lostCount = 0;
        this.lateCount = 0;
        long j5 = 0;
        this.underRunTimes = j5;
        this.underRunCount = j5;
        this.underRunStart = j5;
    }

    public AudioJitterBuffer setAudioFormat(int i, int i2, int i3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setJitterPrefetchSize sampleRate=");
        sb.append(i);
        sb.append(" channelSize=");
        sb.append(i2);
        sb.append(" sampleSize=");
        sb.append(i3);
        Logger.i("AudioJitterBuffer", StringBuilderCache.release(sb));
        this.mSampleRate = i;
        this.mChannelSize = i2;
        this.mSampleSize = i3;
        return this;
    }
}
