package X;

import android.content.Context;
import android.net.Uri;
import android.view.Surface;
import com.ss.android.ugc.aweme.live.alphaplayer.model.VideoInfo;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttm.player.TTPlayerConfiger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IsX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2401221IsX extends C658060Pkn<C2401221IsX> {
    public C2401191IsU g;
    public MediaPlayer.OnSeekCompleteListener h;
    public final C183C i;
    public final C183B j;
    public final C183D k;
    public final C183E l;

    /* renamed from: m, reason: collision with root package name */
    public final C1HDP f5044m;

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void pause() {
        C2401191IsU c2401191IsU = this.g;
        if (c2401191IsU != null) {
            c2401191IsU.pause();
        }
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void prepareAsync() {
        C2401191IsU c2401191IsU = this.g;
        if (c2401191IsU != null) {
            c2401191IsU.prepareAsync();
        }
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void release() {
        C2401191IsU c2401191IsU = this.g;
        if (c2401191IsU != null) {
            c2401191IsU.release();
        }
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void reset() {
        C2401191IsU c2401191IsU = this.g;
        if (c2401191IsU != null) {
            c2401191IsU.reset();
        }
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void start() {
        C2401191IsU c2401191IsU = this.g;
        if (c2401191IsU != null) {
            c2401191IsU.start();
        }
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void stop() {
        C2401191IsU c2401191IsU = this.g;
        if (c2401191IsU != null) {
            c2401191IsU.stop();
        }
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void LIZIZ() {
        C2401191IsU c2401191IsU = this.g;
        if (c2401191IsU != null) {
            c2401191IsU.setScreenOnWhilePlaying(true);
        }
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final String LJI() {
        String simpleName = C2401221IsX.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final int getCurrentPosition() {
        C2401191IsU c2401191IsU = this.g;
        if (c2401191IsU != null) {
            return c2401191IsU.getCurrentPosition();
        }
        return 0;
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final boolean isPlaying() {
        C2401191IsU c2401191IsU = this.g;
        if (c2401191IsU == null || !c2401191IsU.isPlaying()) {
            return false;
        }
        return true;
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final VideoInfo getVideoInfo() {
        int videoWidth;
        int videoHeight;
        C2401191IsU c2401191IsU = this.g;
        int duration = 0;
        if (c2401191IsU != null) {
            videoWidth = c2401191IsU.getVideoWidth();
        } else {
            videoWidth = 0;
        }
        C2401191IsU c2401191IsU2 = this.g;
        if (c2401191IsU2 != null) {
            videoHeight = c2401191IsU2.getVideoHeight();
        } else {
            videoHeight = 0;
        }
        C2401191IsU c2401191IsU3 = this.g;
        if (c2401191IsU3 != null) {
            duration = c2401191IsU3.getDuration();
        }
        return new VideoInfo(videoWidth, videoHeight, duration);
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void LIZLLL() {
        TTPlayerConfiger.setValue(2, true);
        TTPlayerConfiger.setValue(1, true);
        TTPlayerConfiger.setValue(11, true);
        C2401191IsU c2401191IsULIZ = C2401191IsU.LIZ(this.b);
        Intrinsics.checkNotNullExpressionValue(c2401191IsULIZ, "create(...)");
        this.g = c2401191IsULIZ;
        c2401191IsULIZ.setIntOption(36, 1);
        C2401191IsU c2401191IsU = this.g;
        if (c2401191IsU != null) {
            c2401191IsU.setOnPreparedListener(this.i);
        }
        C2401191IsU c2401191IsU2 = this.g;
        if (c2401191IsU2 != null) {
            c2401191IsU2.setOnErrorListener(this.j);
        }
        C2401191IsU c2401191IsU3 = this.g;
        if (c2401191IsU3 != null) {
            c2401191IsU3.setOnCompletionListener(this.k);
        }
        C2401191IsU c2401191IsU4 = this.g;
        if (c2401191IsU4 != null) {
            c2401191IsU4.setOnInfoListener(this.l);
        }
        C2401191IsU c2401191IsU5 = this.g;
        if (c2401191IsU5 != null) {
            c2401191IsU5.setOnSeekCompleteListener(this.f5044m);
        }
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void seekTo(int i) {
        C2401191IsU c2401191IsU = this.g;
        if (c2401191IsU != null) {
            c2401191IsU.seekTo(i);
        }
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void setLooping(boolean z) {
        C2401191IsU c2401191IsU = this.g;
        if (c2401191IsU != null) {
            c2401191IsU.setLooping(z);
        }
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void setSurface(Surface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        C2401191IsU c2401191IsU = this.g;
        Intrinsics.checkNotNull(c2401191IsU);
        c2401191IsU.setSurface(surface);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.183C] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.183B] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.183D] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.183E] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1HDP] */
    public C2401221IsX(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = new MediaPlayer.OnPreparedListener() { // from class: X.183C
            @Override // com.ss.ttm.player.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer) {
                C2401221IsX c2401221IsX = this.a;
                InterfaceC657990Pkg<C658060Pkn<T>> interfaceC657990Pkg = c2401221IsX.d;
                if (interfaceC657990Pkg != 0) {
                    interfaceC657990Pkg.LIZ(c2401221IsX.a);
                }
            }
        };
        this.j = new MediaPlayer.OnErrorListener() { // from class: X.183B
            @Override // com.ss.ttm.player.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                C2401221IsX c2401221IsX = this.a;
                InterfaceC657970Pke<C658060Pkn<T>> interfaceC657970Pke = c2401221IsX.e;
                if (interfaceC657970Pke != 0) {
                    interfaceC657970Pke.LIZ(i, i2, "TTMediaPlayer on error", c2401221IsX.a);
                    return false;
                }
                return false;
            }
        };
        this.k = new MediaPlayer.OnCompletionListener() { // from class: X.183D
            @Override // com.ss.ttm.player.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer) {
                C2401221IsX c2401221IsX = this.a;
                InterfaceC657960Pkd<C658060Pkn<T>> interfaceC657960Pkd = c2401221IsX.c;
                if (interfaceC657960Pkd != 0) {
                    interfaceC657960Pkd.LIZ(c2401221IsX.a);
                }
            }
        };
        this.l = new MediaPlayer.OnInfoListener() { // from class: X.183E
            @Override // com.ss.ttm.player.MediaPlayer.OnInfoListener
            public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
                C2401221IsX c2401221IsX;
                InterfaceC657980Pkf<C658060Pkn<T>> interfaceC657980Pkf;
                if (i == 3 && (interfaceC657980Pkf = (c2401221IsX = this.a).f) != 0) {
                    interfaceC657980Pkf.LIZ(c2401221IsX.a);
                    return false;
                }
                return false;
            }
        };
        this.f5044m = new MediaPlayer.OnSeekCompleteListener() { // from class: X.1HDP
            @Override // com.ss.ttm.player.MediaPlayer.OnSeekCompleteListener
            public final void onSeekComplete(MediaPlayer mediaPlayer) {
                MediaPlayer.OnSeekCompleteListener onSeekCompleteListener = this.a.h;
                if (onSeekCompleteListener != null) {
                    onSeekCompleteListener.onSeekComplete(mediaPlayer);
                }
            }
        };
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void setDataSource(String dataPath) {
        C2401191IsU c2401191IsU;
        Intrinsics.checkNotNullParameter(dataPath, "dataPath");
        if (isPlaying() && (c2401191IsU = this.g) != null) {
            c2401191IsU.stop();
        }
        C2401191IsU c2401191IsU2 = this.g;
        if (c2401191IsU2 != null) {
            c2401191IsU2.reset();
        }
        C2401191IsU c2401191IsU3 = this.g;
        if (c2401191IsU3 != null) {
            c2401191IsU3.setDataSource(this.b, Uri.parse(dataPath));
        }
    }
}
