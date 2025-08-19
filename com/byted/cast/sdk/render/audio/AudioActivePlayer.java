package com.byted.cast.sdk.render.audio;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.ContextManager;
import com.byted.cast.sdk.RTCAudioProfile;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* loaded from: classes43.dex */
public class AudioActivePlayer {
    public byte[] mAudioBuffer;
    public IAudioFrameReader mAudioFrameReader;
    public Runnable mAudioPlayRunnable = new Runnable() { // from class: com.byted.cast.sdk.render.audio.AudioActivePlayer.1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            while (!AudioActivePlayer.this.mIsLoopExit) {
                AudioActivePlayer audioActivePlayer = AudioActivePlayer.this;
                int audioFrame = audioActivePlayer.mAudioFrameReader.readAudioFrame(audioActivePlayer.mAudioBuffer);
                AudioActivePlayer audioActivePlayer2 = AudioActivePlayer.this;
                byte[] bArr = audioActivePlayer2.mAudioBuffer;
                if (audioFrame == bArr.length) {
                    audioActivePlayer2.playback(bArr);
                }
            }
        }
    };
    public AudioTrack mAudioTrack;
    public ContextManager.CastContext mCastContext;
    public volatile boolean mIsLoopExit;
    public volatile boolean mIsPlayStarted;
    public CastLogger mLogger;
    public Thread mPlayThread;

    public interface IAudioFrameReader {
        int readAudioFrame(byte[] bArr);
    }

    public boolean isStarted() {
        return this.mIsPlayStarted;
    }

    public int getCurrentSampleRate() {
        AudioTrack audioTrack = this.mAudioTrack;
        if (audioTrack != null) {
            return audioTrack.getSampleRate();
        }
        this.mLogger.w("AudioActivePlayer", "can not get sample rate, mAudioTrack is null!");
        return -1;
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
            this.mLogger.e("AudioActivePlayer", e.getMessage());
        }
        if (this.mAudioTrack.getPlayState() == 3) {
            this.mAudioTrack.stop();
        }
        this.mAudioTrack.release();
        this.mIsPlayStarted = false;
        this.mLogger.d("AudioActivePlayer", "AudioPlayer stop success !");
    }

    public boolean playback(byte[] bArr) {
        return playback(bArr, 0, bArr.length);
    }

    public void setOnRoutingChangedListener(AudioRouting.OnRoutingChangedListener onRoutingChangedListener) {
        AudioTrack audioTrack = this.mAudioTrack;
        if (audioTrack != null && Build.VERSION.SDK_INT >= 24) {
            audioTrack.addOnRoutingChangedListener(onRoutingChangedListener, (Handler) null);
        }
    }

    public AudioActivePlayer(IAudioFrameReader iAudioFrameReader, ContextManager.CastContext castContext) {
        this.mAudioFrameReader = iAudioFrameReader;
        this.mCastContext = castContext;
        this.mLogger = ContextManager.getLogger(castContext);
    }

    private boolean playback(byte[] bArr, int i, int i2) throws IllegalStateException {
        if (!this.mIsPlayStarted) {
            this.mLogger.e("AudioActivePlayer", "Player not started !");
            return false;
        }
        if (this.mAudioTrack.write(bArr, i, i2) != i2) {
            this.mLogger.e("AudioActivePlayer", "Could not write all the samples to the audio device !");
        }
        if (this.mIsPlayStarted) {
            this.mAudioTrack.play();
            return true;
        }
        return true;
    }

    public boolean start(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        if (this.mIsPlayStarted) {
            return false;
        }
        if (i3 == 1) {
            i5 = 4;
        } else {
            i5 = 12;
        }
        if (i4 == 8) {
            i6 = 3;
        } else {
            i6 = 2;
        }
        int minBufferSize = AudioTrack.getMinBufferSize(i2, i5, i6);
        if (minBufferSize == -2) {
            this.mLogger.e("AudioActivePlayer", "Invalid parameter !");
            return false;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.mAudioTrack = new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).build()).setPerformanceMode(1).setAudioFormat(new AudioFormat.Builder().setSampleRate(i2).setEncoding(i6).setChannelMask(i5).build()).setTransferMode(1).setBufferSizeInBytes(minBufferSize).build();
        } else {
            this.mAudioTrack = new AudioTrack(i, i2, i5, i6, minBufferSize, 1);
        }
        if (this.mAudioTrack.getState() == 0) {
            this.mLogger.e("AudioActivePlayer", "AudioTrack initialize fail !");
            return false;
        }
        this.mAudioBuffer = new byte[RTCAudioProfile.getFrameSize(i2)];
        this.mIsLoopExit = false;
        TransmitThread transmitThread = new TransmitThread(this.mAudioPlayRunnable, "AudioPlayerThread");
        this.mPlayThread = transmitThread;
        ThreadMethodProxy.setPriority(transmitThread, 10);
        ThreadMethodProxy.start(this.mPlayThread);
        this.mIsPlayStarted = true;
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioPlayer start success: ");
        sb.append(i2);
        sb.append(", ");
        sb.append(i3);
        sb.append(", ");
        sb.append(i4);
        sb.append(", ");
        sb.append(minBufferSize);
        castLogger.d("AudioActivePlayer", StringBuilderCache.release(sb));
        return true;
    }
}
