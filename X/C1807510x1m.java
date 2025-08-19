package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.media.AudioManager;
import android.media.MediaPlayer;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.io.Closeable;
import java.io.IOException;

/* renamed from: X.0x1m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1807510x1m implements MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, Closeable {
    public final Activity a;
    public MediaPlayer b;
    public boolean c;
    public boolean d = true;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        MediaPlayer mediaPlayer = this.b;
        if (mediaPlayer != null) {
            mediaPlayer.release();
            this.b = null;
        }
    }

    public final synchronized void LIZIZ() {
        MediaPlayer mediaPlayer;
        if (this.c && (mediaPlayer = this.b) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(mediaPlayer);
        }
    }

    public final synchronized void LIZJ() {
        boolean z = this.d;
        Activity activity = this.a;
        if (z && ((AudioManager) activity.getSystemService("audio")).getRingerMode() != 2) {
            z = false;
        }
        this.c = z;
        if (z && this.b == null) {
            this.a.setVolumeControlStream(3);
            this.b = LIZ(this.a);
        }
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) throws IllegalStateException {
        mediaPlayer.seekTo(0);
    }

    public C1807510x1m(Activity activity) {
        this.a = activity;
        LIZJ();
    }

    public final MediaPlayer LIZ(Context context) throws IllegalStateException, Resources.NotFoundException, IOException {
        MediaPlayer mediaPlayer = new MediaPlayer();
        mediaPlayer.setAudioStreamType(3);
        mediaPlayer.setOnCompletionListener(this);
        mediaPlayer.setOnErrorListener(this);
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = context.getResources().openRawResourceFd(R.raw.zxing_beep);
            try {
                mediaPlayer.setDataSource(assetFileDescriptorOpenRawResourceFd.getFileDescriptor(), assetFileDescriptorOpenRawResourceFd.getStartOffset(), assetFileDescriptorOpenRawResourceFd.getLength());
                assetFileDescriptorOpenRawResourceFd.close();
                mediaPlayer.setVolume(0.1f, 0.1f);
                mediaPlayer.prepare();
                return mediaPlayer;
            } catch (Throwable th) {
                assetFileDescriptorOpenRawResourceFd.close();
                throw th;
            }
        } catch (IOException unused) {
            mediaPlayer.release();
            return null;
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final synchronized boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        if (i == 100) {
            this.a.finish();
        } else {
            mediaPlayer.release();
            this.b = null;
            LIZJ();
        }
        return true;
    }
}
