package com.byted.cast.sdk.render.audio;

import com.GlobalProxyLancet;
import com.byted.cast.sdk.RTCAudioProfile;
import com.byted.cast.sdk.log.Logger;
import com.byted.cast.sdk.log.LoggerManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* loaded from: classes30.dex */
public class FastPlayer {
    public long enginehandle;
    public byte[] mAudioBuffer;
    public IAudioFrameReader mAudioFrameReader;
    public Runnable mAudioPlayRunnable = new Runnable() { // from class: com.byted.cast.sdk.render.audio.FastPlayer.1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            while (!FastPlayer.this.mIsLoopExit) {
                FastPlayer fastPlayer = FastPlayer.this;
                int audioFrame = fastPlayer.mAudioFrameReader.readAudioFrame(fastPlayer.mAudioBuffer);
                FastPlayer fastPlayer2 = FastPlayer.this;
                byte[] bArr = fastPlayer2.mAudioBuffer;
                if (audioFrame == bArr.length) {
                    fastPlayer2.playback(bArr);
                }
            }
        }
    };
    public volatile boolean mIsLoopExit;
    public volatile boolean mIsPlayStarted;
    public Logger mLogger;
    public String mMirrorId;
    public Thread mPlayThread;

    public interface IAudioFrameReader {
        int readAudioFrame(byte[] bArr);
    }

    private native long native_setup();

    private native int native_start(long j);

    private native void native_stop(long j);

    private native int native_write(long j, byte[] bArr, int i);

    public boolean isStarted() {
        return this.mIsPlayStarted;
    }

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("oboeplayer_jni");
    }

    public void stop() {
        if (!this.mIsPlayStarted) {
            return;
        }
        this.mIsLoopExit = true;
        try {
            this.mPlayThread.interrupt();
            ThreadMethodProxy.join(this.mPlayThread, 1000L);
        } catch (InterruptedException e) {
            this.mLogger.e("FastPlayer", e.getMessage());
        }
        native_stop(this.enginehandle);
        this.mIsPlayStarted = false;
        this.mLogger.d("FastPlayer", "FastPlayer stop success !");
    }

    public boolean playback(byte[] bArr) {
        return playback(bArr, 0, bArr.length);
    }

    public FastPlayer(IAudioFrameReader iAudioFrameReader, String str) {
        this.mMirrorId = str;
        this.mLogger = LoggerManager.getLogger(str);
        this.mAudioFrameReader = iAudioFrameReader;
        if (this.enginehandle == 0) {
            this.enginehandle = native_setup();
        }
    }

    private boolean playback(byte[] bArr, int i, int i2) {
        if (!this.mIsPlayStarted) {
            this.mLogger.e("FastPlayer", "Player not started !");
            return false;
        }
        native_write(this.enginehandle, bArr, i2);
        return true;
    }

    public boolean start(int i, int i2, int i3, int i4) {
        if (this.mIsPlayStarted) {
            return false;
        }
        native_start(this.enginehandle);
        this.mAudioBuffer = new byte[RTCAudioProfile.getFrameSize(i2)];
        this.mIsLoopExit = false;
        TransmitThread transmitThread = new TransmitThread(this.mAudioPlayRunnable, "FastPlayerThread");
        this.mPlayThread = transmitThread;
        ThreadMethodProxy.setPriority(transmitThread, 10);
        ThreadMethodProxy.start(this.mPlayThread);
        this.mIsPlayStarted = true;
        Logger logger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FastPlayer start success: ");
        sb.append(i2);
        sb.append(", ");
        sb.append(i3);
        sb.append(", ");
        sb.append(i4);
        logger.d("FastPlayer", StringBuilderCache.release(sb));
        return true;
    }
}
