package X;

import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.canvas.KryptonLLog;
import com.lynx.canvas.KryptonVideoPlayer;
import java.io.IOException;

/* renamed from: X.0x3d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1808660x3d implements KryptonVideoPlayer, MediaPlayer.OnPreparedListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnSeekCompleteListener {
    public final MediaPlayer a;
    public KryptonVideoPlayer.Listener b;
    public final Context c;
    public int d;
    public int e;
    public int f;
    public double g;

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final int getRotation() {
        return 0;
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final int getDuration() {
        return this.f;
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final int getVideoHeight() {
        return this.e;
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final int getVideoWidth() {
        return this.d;
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final boolean getLooping() {
        return this.a.isLooping();
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final boolean isPlaying() {
        return this.a.isPlaying();
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final double getCurrentTime() {
        if (!this.a.isPlaying()) {
            return this.g;
        }
        return this.a.getCurrentPosition() / 1000.0d;
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final void pause() {
        try {
            this.g = this.a.getCurrentPosition() / 1000.0d;
            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_pause(this.a);
            KryptonVideoPlayer.Listener listener = this.b;
            if (listener != null) {
                listener.onPaused(this);
            }
        } catch (IllegalStateException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pause exception:");
            sb.append(e.getMessage());
            KryptonLLog.e("Player default", StringBuilderCache.release(sb));
        }
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final void play() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(this.a);
            KryptonVideoPlayer.Listener listener = this.b;
            if (listener != null) {
                listener.onStartPlay(this);
            }
        } catch (IllegalStateException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("play exception:");
            sb.append(e.getMessage());
            KryptonLLog.e("Player default", StringBuilderCache.release(sb));
        }
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final void prepare() throws IllegalStateException {
        try {
            this.a.prepareAsync();
        } catch (IllegalStateException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prepareAsync exception: ");
            sb.append(e.getMessage());
            KryptonLLog.e("Player default", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("prepareAsync exception:");
            sb2.append(e.getMessage());
            LIZ(StringBuilderCache.release(sb2));
        }
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final void release() {
        try {
            this.a.release();
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("release exception:");
            sb.append(e.getMessage());
            KryptonLLog.e("Player default", StringBuilderCache.release(sb));
        }
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final void setListener(KryptonVideoPlayer.Listener listener) {
        this.b = listener;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        KryptonVideoPlayer.Listener listener = this.b;
        if (listener != null) {
            listener.onCompletion(this);
        }
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public final void onSeekComplete(MediaPlayer mediaPlayer) {
        KryptonVideoPlayer.Listener listener = this.b;
        if (listener != null) {
            listener.onSeekComplete(this);
        }
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final void setLooping(boolean z) {
        this.a.setLooping(z);
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final void setVolume(double d) {
        float f = (float) d;
        this.a.setVolume(f, f);
    }

    public final void LIZ(String str) {
        KryptonVideoPlayer.Listener listener = this.b;
        if (listener != null) {
            listener.onError(this, new Error(str));
        }
    }

    public C1808660x3d(Context context) {
        this.c = context;
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.a = mediaPlayer;
        mediaPlayer.setOnPreparedListener(this);
        mediaPlayer.setOnErrorListener(this);
        mediaPlayer.setOnCompletionListener(this);
        mediaPlayer.setOnSeekCompleteListener(this);
        mediaPlayer.setOnInfoListener(this);
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        KryptonLLog.i("Player default", "onPrepared");
        if (this.b != null) {
            this.d = this.a.getVideoWidth();
            this.e = this.a.getVideoHeight();
            this.f = this.a.getDuration();
            this.b.onPrepared(this);
        }
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final void setCurrentTime(double d) throws IllegalStateException {
        int i = (int) (d * 1000.0d);
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                this.a.seekTo(i, 3);
            } else {
                this.a.seekTo(i);
            }
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("seekTo exception:");
            sb.append(e.getMessage());
            KryptonLLog.e("Player default", StringBuilderCache.release(sb));
        }
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final void setSurface(Surface surface) {
        try {
            this.a.setSurface(surface);
        } catch (IllegalStateException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setSurface exception:");
            sb.append(e.getMessage());
            KryptonLLog.e("Player default", StringBuilderCache.release(sb));
        }
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public final void setDataSource(String str) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        try {
            this.a.reset();
            this.g = 0.0d;
            try {
                this.a.setDataSource(this.c, Uri.parse(str));
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setDataSource exception: ");
                sb.append(e.getMessage());
                KryptonLLog.e("Player default", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("setDataSource exception:");
                sb2.append(e.getMessage());
                LIZ(StringBuilderCache.release(sb2));
            }
        } catch (Exception e2) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("reset exception: ");
            sb3.append(e2.getMessage());
            KryptonLLog.e("Player default", StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("reset exception:");
            sb4.append(e2.getMessage());
            LIZ(StringBuilderCache.release(sb4));
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onError what ");
        sb.append(i);
        sb.append(" extra ");
        sb.append(i2);
        KryptonLLog.i("Player default", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("what: ");
        sb2.append(i);
        sb2.append(", extra: ");
        sb2.append(i2);
        LIZ(StringBuilderCache.release(sb2));
        return false;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onInfo what ");
        sb.append(i);
        sb.append(" extra ");
        sb.append(i2);
        KryptonLLog.i("Player default", StringBuilderCache.release(sb));
        if (i == 3) {
            KryptonVideoPlayer.Listener listener = this.b;
            if (listener != null) {
                listener.onRenderStart(this);
                return true;
            }
            return true;
        }
        return false;
    }
}
