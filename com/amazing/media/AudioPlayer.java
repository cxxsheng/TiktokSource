package com.amazing.media;

import android.media.MediaPlayer;
import com.GlobalProxyLancet;
import java.io.IOException;

/* loaded from: classes30.dex */
public class AudioPlayer {
    public MediaPlayer LIZ = new MediaPlayer();
    public final String LIZIZ;

    public boolean isPlaying() {
        return this.LIZ.isPlaying();
    }

    public void pause() throws IllegalStateException {
        GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_pause(this.LIZ);
    }

    public void resume() throws IllegalStateException {
        GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(this.LIZ);
    }

    public void stop() throws IllegalStateException {
        GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_stop(this.LIZ);
    }

    public void destroy() throws IllegalStateException {
        MediaPlayer mediaPlayer = this.LIZ;
        if (mediaPlayer != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_stop(mediaPlayer);
            this.LIZ.release();
            this.LIZ = null;
        }
    }

    public void play() throws IllegalStateException {
        this.LIZ.reset();
        if (prepare()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(this.LIZ);
        }
    }

    public boolean prepare() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        try {
            this.LIZ.setDataSource(this.LIZIZ);
            this.LIZ.setAudioStreamType(3);
            this.LIZ.prepare();
            return true;
        } catch (IOException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public void setLoop(boolean z) {
        this.LIZ.setLooping(z);
    }

    public AudioPlayer(String str) {
        this.LIZIZ = str;
    }
}
