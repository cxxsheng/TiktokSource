package X;

import android.content.Context;
import android.net.Uri;
import android.view.Surface;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftRoomEffectSwitchService;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.live.alphaplayer.model.VideoInfo;
import com.ss.ttm.player.MediaPlayer;
import kotlin.reflect.KProperty;

/* renamed from: X.17yT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21246217yT extends C658060Pkn<C21246217yT> {
    public final Context g;
    public C2401201IsV h;
    public final C21246317yU i;
    public final C212619182k j;
    public final C21246417yV k;
    public final C21246517yW l;

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final String LJI() {
        return "TTGiftPlayerImpl";
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void LIZIZ() {
        this.h.setScreenOnWhilePlaying(true);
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
    public final VideoInfo getVideoInfo() {
        return new VideoInfo(this.h.getVideoWidth(), this.h.getVideoHeight(), this.h.getDuration());
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void pause() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pause() called with player : [");
        sb.append(this.h);
        sb.append("]");
        C21223317um.LIZ("Alpha-TTPlayer", StringBuilderCache.release(sb));
        this.h.pause();
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void release() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release() called with player : [");
        sb.append(this.h);
        sb.append("]");
        C21223317um.LIZ("Alpha-TTPlayer", StringBuilderCache.release(sb));
        this.h.release();
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void reset() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reset() called with player : [");
        sb.append(this.h);
        sb.append("]");
        C21223317um.LIZ("Alpha-TTPlayer", StringBuilderCache.release(sb));
        this.h.reset();
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void start() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start() called with player : [");
        sb.append(this.h);
        sb.append("]");
        C21223317um.LIZ("Alpha-TTPlayer", StringBuilderCache.release(sb));
        this.h.start();
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void stop() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stop() called with player : [");
        sb.append(this.h);
        sb.append("]");
        C21223317um.LIZ("Alpha-TTPlayer", StringBuilderCache.release(sb));
        this.h.stop();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00bf A[Catch: all -> 0x00fb, TryCatch #0 {, blocks: (B:10:0x0041, B:15:0x0081, B:19:0x00ae, B:20:0x00bf, B:22:0x00c3, B:23:0x00c9, B:14:0x0070, B:17:0x0085, B:12:0x0047), top: B:31:0x0041, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c3 A[Catch: all -> 0x00fb, TryCatch #0 {, blocks: (B:10:0x0041, B:15:0x0081, B:19:0x00ae, B:20:0x00bf, B:22:0x00c3, B:23:0x00c9, B:14:0x0070, B:17:0x0085, B:12:0x0047), top: B:31:0x0041, inners: #1, #2 }] */
    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21246217yT.LIZLLL():void");
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void prepareAsync() {
        Boolean value;
        Object objLJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prepareAsync() called with player : [");
        sb.append(this.h);
        sb.append("]");
        C21223317um.LIZ("Alpha-TTPlayer", StringBuilderCache.release(sb));
        C2401201IsV c2401201IsV = this.h;
        if (C1646440spz.LJIIIZ().LIZJ()) {
            KProperty<Object>[] kPropertyArr = C1641900sif.LIZ;
            GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
            if (giftScopeLIZIZ != null) {
                ScopeManager.LIZ.getClass();
                objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftRoomEffectSwitchService.class);
            } else {
                objLJFF = null;
            }
            GiftRoomEffectSwitchService giftRoomEffectSwitchService = (GiftRoomEffectSwitchService) objLJFF;
            if (giftRoomEffectSwitchService != null) {
                value = Boolean.valueOf(giftRoomEffectSwitchService.LIZ());
            } else {
                value = Boolean.TRUE;
            }
        } else if (C1644670sn8.LIZIZ() != null && C1644670sn8.LIZIZ().gl1().getValue() != null) {
            value = C1644670sn8.LIZIZ().gl1().getValue();
        } else {
            value = Boolean.TRUE;
        }
        c2401201IsV.setIsMute(!value.booleanValue());
        this.h.prepareAsync();
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void setLooping(boolean z) {
        this.h.setLooping(z);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.17yU] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.182k] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.17yV] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.17yW] */
    public C21246217yT(Context context) {
        super(context);
        this.i = new MediaPlayer.OnPreparedListener() { // from class: X.17yU
            @Override // com.ss.ttm.player.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer) {
                C21246217yT c21246217yT = this.a;
                InterfaceC657990Pkg<C658060Pkn<T>> interfaceC657990Pkg = c21246217yT.d;
                if (interfaceC657990Pkg != 0) {
                    interfaceC657990Pkg.LIZ(c21246217yT.a);
                }
            }
        };
        this.j = new MediaPlayer.OnErrorListener() { // from class: X.182k
            @Override // com.ss.ttm.player.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                C21246217yT c21246217yT = this.a;
                InterfaceC657970Pke<C658060Pkn<T>> interfaceC657970Pke = c21246217yT.e;
                if (interfaceC657970Pke != 0) {
                    interfaceC657970Pke.LIZ(i, i2, "TTMediaPlayer on error", c21246217yT.a);
                    return false;
                }
                return false;
            }
        };
        this.k = new MediaPlayer.OnCompletionListener() { // from class: X.17yV
            @Override // com.ss.ttm.player.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer) {
                C21246217yT c21246217yT = this.a;
                InterfaceC657960Pkd<C658060Pkn<T>> interfaceC657960Pkd = c21246217yT.c;
                if (interfaceC657960Pkd != 0) {
                    interfaceC657960Pkd.LIZ(c21246217yT.a);
                }
            }
        };
        this.l = new MediaPlayer.OnInfoListener() { // from class: X.17yW
            @Override // com.ss.ttm.player.MediaPlayer.OnInfoListener
            public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
                C21246217yT c21246217yT;
                InterfaceC657980Pkf<C658060Pkn<T>> interfaceC657980Pkf;
                if (i == 3 && (interfaceC657980Pkf = (c21246217yT = this.a).f) != 0) {
                    interfaceC657980Pkf.LIZ(c21246217yT.a);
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
        C21223317um.LIZ("Alpha-TTPlayer", StringBuilderCache.release(sb));
        if (this.h.isPlaying()) {
            this.h.stop();
        }
        this.h.reset();
        this.h.setDataSource(this.g, Uri.parse(str));
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void setSurface(Surface surface) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSurface() called with player : [");
        sb.append(this.h);
        sb.append("]");
        C21223317um.LIZ("Alpha-TTPlayer", StringBuilderCache.release(sb));
        this.h.setSurface(surface);
    }
}
