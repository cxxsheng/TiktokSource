package X;

import android.content.Context;
import android.net.Uri;
import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;
import com.ss.android.ugc.aweme.live.alphaplayer.model.VideoInfo;
import com.ss.ttm.player.MediaPlayer;

/* renamed from: X.182v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212630182v extends C658060Pkn<C212630182v> {
    public final Context g;
    public C2401211IsW h;
    public InterfaceC212633182y i;
    public final C212631182w j;
    public final C212627182s k;
    public final C212628182t l;

    /* renamed from: m, reason: collision with root package name */
    public final C212629182u f4452m;

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final String LJI() {
        return C212630182v.class.getSimpleName();
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final boolean isPlaying() {
        return this.h.isPlaying();
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final int getCurrentPosition() {
        C2401211IsW c2401211IsW = this.h;
        if (c2401211IsW == null) {
            LLog.e("x-alpha-video", "player is null when getCurrentPosition");
            return -1;
        }
        return c2401211IsW.getCurrentPosition();
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final VideoInfo getVideoInfo() {
        return new VideoInfo(this.h.getVideoWidth(), this.h.getVideoHeight(), this.h.getDuration());
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setScreenOnWhilePlaying(");
        sb.append(true);
        sb.append(") called with player : [");
        sb.append(this.h);
        sb.append("]");
        LLog.i("x-alpha-video", StringBuilderCache.release(sb));
        this.h.setScreenOnWhilePlaying(true);
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void pause() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pause() called with player : [");
        sb.append(this.h);
        sb.append("]");
        LLog.i("x-alpha-video", StringBuilderCache.release(sb));
        this.h.pause();
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void prepareAsync() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prepareAsync() called with player : [");
        sb.append(this.h);
        sb.append("]");
        LLog.i("x-alpha-video", StringBuilderCache.release(sb));
        this.h.prepareAsync();
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void release() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release() called with player : [");
        sb.append(this.h);
        sb.append("]");
        LLog.i("x-alpha-video", StringBuilderCache.release(sb));
        this.h.release();
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void reset() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reset() called with player : [");
        sb.append(this.h);
        sb.append("]");
        LLog.i("x-alpha-video", StringBuilderCache.release(sb));
        this.h.reset();
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void start() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start() called with player : [");
        sb.append(this.h);
        sb.append("]");
        LLog.i("x-alpha-video", StringBuilderCache.release(sb));
        this.h.start();
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void stop() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stop() called with player : [");
        sb.append(this.h);
        sb.append("]");
        LLog.i("x-alpha-video", StringBuilderCache.release(sb));
        this.h.stop();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0096 A[Catch: all -> 0x012b, TryCatch #2 {, blocks: (B:4:0x0017, B:9:0x0058, B:13:0x0085, B:14:0x0096, B:16:0x009a, B:17:0x00a0, B:8:0x0047, B:11:0x005c, B:6:0x001e), top: B:35:0x0017, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x009a A[Catch: all -> 0x012b, TryCatch #2 {, blocks: (B:4:0x0017, B:9:0x0058, B:13:0x0085, B:14:0x0096, B:16:0x009a, B:17:0x00a0, B:8:0x0047, B:11:0x005c, B:6:0x001e), top: B:35:0x0017, inners: #0, #1 }] */
    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C212630182v.LIZLLL():void");
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void seekTo(int i) {
        C2401211IsW c2401211IsW = this.h;
        if (c2401211IsW != null) {
            c2401211IsW.seekTo(i);
        }
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void setSurface(Surface surface) {
        this.h.setSurface(surface);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.182w] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.182s] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.182t] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.182u] */
    public C212630182v(Context context) {
        super(context);
        this.j = new MediaPlayer.OnPreparedListener() { // from class: X.182w
            @Override // com.ss.ttm.player.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer) {
                if (this.a.d != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Prepare success with player : [");
                    sb.append(this.a.h);
                    sb.append("]");
                    LLog.i("x-alpha-video", StringBuilderCache.release(sb));
                    C212630182v c212630182v = this.a;
                    c212630182v.d.LIZ(c212630182v.a);
                }
            }
        };
        this.k = new MediaPlayer.OnErrorListener() { // from class: X.182s
            @Override // com.ss.ttm.player.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                C212630182v c212630182v = this.a;
                InterfaceC657970Pke<C658060Pkn<T>> interfaceC657970Pke = c212630182v.e;
                if (interfaceC657970Pke != 0) {
                    interfaceC657970Pke.LIZ(i, i2, "TTMediaPlayer on error", c212630182v.a);
                    return false;
                }
                return false;
            }
        };
        this.l = new MediaPlayer.OnCompletionListener() { // from class: X.182t
            @Override // com.ss.ttm.player.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer) {
                C212630182v c212630182v = this.a;
                InterfaceC657960Pkd<C658060Pkn<T>> interfaceC657960Pkd = c212630182v.c;
                if (interfaceC657960Pkd != 0) {
                    interfaceC657960Pkd.LIZ(c212630182v.a);
                }
            }
        };
        this.f4452m = new MediaPlayer.OnInfoListener() { // from class: X.182u
            @Override // com.ss.ttm.player.MediaPlayer.OnInfoListener
            public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
                C212630182v c212630182v;
                InterfaceC657980Pkf<C658060Pkn<T>> interfaceC657980Pkf;
                if (i == 3 && (interfaceC657980Pkf = (c212630182v = this.a).f) != 0) {
                    interfaceC657980Pkf.LIZ(c212630182v.a);
                    return false;
                }
                return false;
            }
        };
        this.g = context;
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void setDataSource(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setDataSource() called with player : [");
        sb.append(this.h);
        sb.append("]");
        LLog.i("x-alpha-video", StringBuilderCache.release(sb));
        if (this.h.isPlaying()) {
            this.h.stop();
        }
        this.h.reset();
        this.h.setDataSource(this.g, Uri.parse(str));
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void setLooping(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setLooping(");
        sb.append(z);
        sb.append(") called with player : [");
        sb.append(this.h);
        sb.append("]");
        LLog.i("x-alpha-video", StringBuilderCache.release(sb));
        this.h.setLooping(z);
    }
}
