package X;

import android.content.Context;
import android.net.Uri;
import android.view.Surface;
import com.ss.android.ugc.aweme.live.alphaplayer.model.VideoInfo;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttm.player.TTPlayerConfiger;

/* renamed from: X.1Isa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2401251Isa extends C658060Pkn<C2401251Isa> {
    public final Context g;
    public C2401191IsU h;
    public final AnonymousClass1838 i;
    public final AnonymousClass1837 j;
    public final AnonymousClass1839 k;
    public final C183A l;

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void LIZIZ() {
        this.h.setScreenOnWhilePlaying(true);
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final String LJI() {
        return C2401251Isa.class.getSimpleName();
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final int getCurrentPosition() {
        return this.h.getCurrentPosition();
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final boolean isPlaying() {
        return this.h.isPlaying();
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void pause() {
        this.h.pause();
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void prepareAsync() {
        this.h.prepareAsync();
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void release() {
        this.h.release();
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void reset() {
        this.h.reset();
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void start() {
        this.h.start();
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void stop() {
        this.h.stop();
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final VideoInfo getVideoInfo() {
        return new VideoInfo(this.h.getVideoWidth(), this.h.getVideoHeight(), this.h.getDuration());
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void LIZLLL() throws Exception {
        TTPlayerConfiger.setValue(2, true);
        TTPlayerConfiger.setValue(1, true);
        TTPlayerConfiger.setValue(11, true);
        C2401191IsU c2401191IsULIZ = C2401191IsU.LIZ(this.g);
        if (c2401191IsULIZ == null) {
            TTPlayerConfiger.setValue(2, true);
            TTPlayerConfiger.setValue(1, true);
            TTPlayerConfiger.setValue(11, true);
            c2401191IsULIZ = C2401191IsU.LIZ(this.g);
            if (c2401191IsULIZ == null || c2401191IsULIZ.isOSPlayer()) {
                throw new Exception("create ttplayer failure");
            }
        }
        this.h = c2401191IsULIZ;
        c2401191IsULIZ.setIntOption(36, 1);
        this.h.setOnPreparedListener(this.i);
        this.h.setOnErrorListener(this.j);
        this.h.setOnCompletionListener(this.k);
        this.h.setOnInfoListener(this.l);
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void seekTo(int i) {
        this.h.seekTo(i);
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void setLooping(boolean z) {
        this.h.setLooping(z);
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void setSurface(Surface surface) {
        this.h.setSurface(surface);
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void setDataSource(String str) {
        if (this.h.isPlaying()) {
            this.h.stop();
        }
        this.h.reset();
        this.h.setDataSource(this.g, Uri.parse(str));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1838] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.1837] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.1839] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.183A] */
    public C2401251Isa(Context context) {
        super(context);
        this.i = new MediaPlayer.OnPreparedListener() { // from class: X.1838
            @Override // com.ss.ttm.player.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer) {
                C2401251Isa c2401251Isa = this.a;
                InterfaceC657990Pkg<C658060Pkn<T>> interfaceC657990Pkg = c2401251Isa.d;
                if (interfaceC657990Pkg != 0) {
                    interfaceC657990Pkg.LIZ(c2401251Isa.a);
                }
            }
        };
        this.j = new MediaPlayer.OnErrorListener() { // from class: X.1837
            @Override // com.ss.ttm.player.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                C2401251Isa c2401251Isa = this.a;
                InterfaceC657970Pke<C658060Pkn<T>> interfaceC657970Pke = c2401251Isa.e;
                if (interfaceC657970Pke != 0) {
                    interfaceC657970Pke.LIZ(i, i2, "TTMediaPlayer on error", c2401251Isa.a);
                    return false;
                }
                return false;
            }
        };
        this.k = new MediaPlayer.OnCompletionListener() { // from class: X.1839
            @Override // com.ss.ttm.player.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer) {
                C2401251Isa c2401251Isa = this.a;
                InterfaceC657960Pkd<C658060Pkn<T>> interfaceC657960Pkd = c2401251Isa.c;
                if (interfaceC657960Pkd != 0) {
                    interfaceC657960Pkd.LIZ(c2401251Isa.a);
                }
            }
        };
        this.l = new MediaPlayer.OnInfoListener() { // from class: X.183A
            @Override // com.ss.ttm.player.MediaPlayer.OnInfoListener
            public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
                C2401251Isa c2401251Isa;
                InterfaceC657980Pkf<C658060Pkn<T>> interfaceC657980Pkf;
                if (i == 3 && (interfaceC657980Pkf = (c2401251Isa = this.a).f) != 0) {
                    interfaceC657980Pkf.LIZ(c2401251Isa.a);
                    return false;
                }
                return false;
            }
        };
        this.g = context;
    }
}
