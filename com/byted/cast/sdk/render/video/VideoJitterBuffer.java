package com.byted.cast.sdk.render.video;

import android.media.MediaCodec;
import android.media.MediaFormat;
import com.byted.cast.sdk.render.audio.AudioJitterBuffer;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ConcurrentSkipListMap;

/* loaded from: classes43.dex */
public class VideoJitterBuffer {
    public static volatile VideoJitterBuffer mInstance;
    public boolean isRenderClockRunning;
    public Thread mDecodeThread;
    public Thread mRenderThread;
    public Object mSyncLock = new Object();
    public ConcurrentSkipListMap<Long, byte[]> mJitterBuffer = new ConcurrentSkipListMap<>();
    public int mJitterPrefetchTime = 100;
    public JITTER_MODE mJitterMode = JITTER_MODE.QUALITY_STATIC_MODE;
    public JITTER_STATE mJitterState = JITTER_STATE.PREFETCH;
    public VideoJitterBufferCallback mCallback = null;
    public volatile long mStartPlaybackSystemTime = 0;
    public long mFirstRenderPacketPts = 0;
    public volatile long mLatestDecodePacketPts = 0;
    public long mFirstPacketArrivalTime = 0;
    public volatile boolean isRunning = true;
    public MediaCodec mMediaCodec = null;
    public MediaCodec.BufferInfo mBufferInfo = null;
    public long preVsyncSeq = 0;
    public long frameCount = 0;
    public int lostFrame = 0;
    public int lagFrame = 0;
    public int lagFrameVsync = 0;
    public int fastFrame = 0;
    public int normalFrame = 0;
    public Runnable mDecodeTask = new Runnable() { // from class: X.1Be4
        @Override // java.lang.Runnable
        public final void run() throws MediaCodec.CryptoException {
            this.a.lambda$new$0();
        }
    };
    public Runnable mRenderTask = new Runnable() { // from class: X.1Be5
        @Override // java.lang.Runnable
        public final void run() throws InterruptedException {
            this.a.lambda$new$1();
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

    public static VideoJitterBuffer getInstance() {
        if (mInstance == null) {
            synchronized (VideoJitterBuffer.class) {
                if (mInstance == null) {
                    mInstance = new VideoJitterBuffer();
                }
            }
        }
        return mInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() throws MediaCodec.CryptoException {
        ThreadMethodProxy.setPriority(ThreadMethodProxy.currentThread(), 10);
        while (this.isRunning) {
            if (this.mJitterState == JITTER_STATE.PREFETCH) {
                doPrefetch();
            } else {
                doProcess();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1() throws InterruptedException {
        ThreadMethodProxy.setPriority(ThreadMethodProxy.currentThread(), 10);
        while (this.isRunning) {
            doRender();
        }
    }

    public void notifyAudioDelayChanged() {
        long currentAudioDelay = AudioJitterBuffer.getInstance().getCurrentAudioDelay();
        if (this.mStartPlaybackSystemTime != 0 && currentAudioDelay != Long.MAX_VALUE) {
            this.mStartPlaybackSystemTime = this.mFirstPacketArrivalTime + currentAudioDelay;
        }
    }

    public void start() {
        this.isRunning = true;
        TransmitThread transmitThread = new TransmitThread(this.mDecodeTask, "VideoDecodeThread");
        this.mDecodeThread = transmitThread;
        ThreadMethodProxy.start(transmitThread);
        TransmitThread transmitThread2 = new TransmitThread(this.mRenderTask, "VideoRenderThread");
        this.mRenderThread = transmitThread2;
        ThreadMethodProxy.start(transmitThread2);
    }

    private void doPrefetch() {
        synchronized (this.mSyncLock) {
            try {
                this.mSyncLock.wait();
                if (this.mJitterMode != JITTER_MODE.LOW_LATENCY_MODE) {
                    Thread.sleep(this.mJitterPrefetchTime);
                }
                this.mJitterState = JITTER_STATE.PROCESS;
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    private void reset() {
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
        this.mMediaCodec = null;
        this.mBufferInfo = null;
    }

    public void stop() {
        this.isRunning = false;
        synchronized (this.mSyncLock) {
            this.mSyncLock.notify();
        }
        try {
            ThreadMethodProxy.join(this.mDecodeThread);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        try {
            ThreadMethodProxy.join(this.mRenderThread);
        } catch (InterruptedException e2) {
            e2.printStackTrace();
        }
        reset();
    }

    private void doProcess() throws MediaCodec.CryptoException {
        if (this.mJitterBuffer.isEmpty()) {
            synchronized (this.mSyncLock) {
                try {
                    this.mSyncLock.wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            return;
        }
        try {
            int iDequeueInputBuffer = this.mMediaCodec.dequeueInputBuffer(-1L);
            if (iDequeueInputBuffer >= 0) {
                this.mLatestDecodePacketPts = this.mJitterBuffer.firstKey().longValue();
                byte[] value = this.mJitterBuffer.pollFirstEntry().getValue();
                this.mMediaCodec.getInputBuffer(iDequeueInputBuffer).put(value);
                this.mMediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, value.length, this.mLatestDecodePacketPts, 0);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void doRender() throws InterruptedException {
        try {
            int iDequeueOutputBuffer = this.mMediaCodec.dequeueOutputBuffer(this.mBufferInfo, 1000000L);
            if (iDequeueOutputBuffer >= 0) {
                if (this.mFirstPacketArrivalTime == 0) {
                    this.mStartPlaybackSystemTime = 0L;
                    this.mFirstRenderPacketPts = this.mBufferInfo.presentationTimeUs;
                } else if (!this.isRenderClockRunning) {
                    this.isRenderClockRunning = true;
                    long currentAudioDelay = AudioJitterBuffer.getInstance().getCurrentAudioDelay();
                    if (currentAudioDelay == Long.MAX_VALUE) {
                        this.mStartPlaybackSystemTime = System.nanoTime() + 33333332;
                    } else {
                        this.mStartPlaybackSystemTime = this.mFirstPacketArrivalTime + currentAudioDelay;
                    }
                    this.mFirstRenderPacketPts = this.mBufferInfo.presentationTimeUs;
                }
                if (this.mJitterMode == JITTER_MODE.LOW_LATENCY_MODE) {
                    this.mMediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, true);
                    return;
                }
                long j = this.mStartPlaybackSystemTime + (this.mBufferInfo.presentationTimeUs - this.mFirstRenderPacketPts);
                long jNanoTime = j - System.nanoTime();
                if (jNanoTime >= 0 && jNanoTime > 900000000) {
                    Thread.sleep((jNanoTime / 1000000) - 300);
                }
                this.mMediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, j);
                return;
            }
            if (iDequeueOutputBuffer != -1 && iDequeueOutputBuffer == -2) {
                MediaFormat outputFormat = this.mMediaCodec.getOutputFormat();
                int integer = outputFormat.getInteger("width");
                int integer2 = outputFormat.getInteger("height");
                VideoJitterBufferCallback videoJitterBufferCallback = this.mCallback;
                if (videoJitterBufferCallback != null) {
                    videoJitterBufferCallback.onVideoSize(integer, integer2);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public VideoJitterBuffer setJitterCallback(VideoJitterBufferCallback videoJitterBufferCallback) {
        this.mCallback = videoJitterBufferCallback;
        return this;
    }

    public VideoJitterBuffer setJitterMode(JITTER_MODE jitter_mode) {
        this.mJitterMode = jitter_mode;
        return this;
    }

    public VideoJitterBuffer setJitterDelay(int i) {
        if (i >= 0 && i <= 1000) {
            this.mJitterPrefetchTime = i;
        }
        return this;
    }

    private void countRenderStatus(long j) {
        long j2 = this.frameCount + 1;
        this.frameCount = j2;
        if (j2 > 1000 && j2 > 1000 && j2 < 19001) {
            long j3 = j / 16666666;
            if (this.preVsyncSeq == 0) {
                this.preVsyncSeq = j3 - 2;
            }
            long j4 = this.preVsyncSeq;
            if (j3 == j4) {
                this.lostFrame++;
            } else if (j3 - j4 > 2) {
                this.lagFrameVsync = (int) (this.lagFrameVsync + ((j3 - j4) - 2));
                this.lagFrame++;
            } else if (j3 - j4 == 1) {
                this.fastFrame++;
            } else {
                this.normalFrame++;
            }
            this.preVsyncSeq = j3;
        }
    }

    public VideoJitterBuffer setMediaCodec(MediaCodec mediaCodec, MediaCodec.BufferInfo bufferInfo) {
        this.mMediaCodec = mediaCodec;
        this.mBufferInfo = bufferInfo;
        return this;
    }

    public void append(byte[] bArr, long j, boolean z) {
        if (z) {
            try {
                j = this.mJitterBuffer.lastKey().longValue() + 1;
            } catch (Exception unused) {
                j -= 2;
            }
        } else if (this.mFirstPacketArrivalTime == 0) {
            this.mFirstPacketArrivalTime = System.nanoTime();
        }
        if (j > this.mLatestDecodePacketPts && !this.mJitterBuffer.containsKey(Long.valueOf(j))) {
            this.mJitterBuffer.put(Long.valueOf(j), bArr);
            synchronized (this.mSyncLock) {
                this.mSyncLock.notify();
            }
        }
        Thread.yield();
    }
}
