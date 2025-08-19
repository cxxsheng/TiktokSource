package X;

import com.ss.android.ugc.aweme.GoldBoosterKtxKt;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotPlayer;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotPlayer$playStatus$1;
import com.ss.android.ugc.aweme.feed.snapshot.SurfaceSnapShotAB;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13yL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20226213yL<T> implements InterfaceC791210Uu4 {
    public static final C20226213yL<T> a = new C20226213yL<>();

    @Override // X.InterfaceC791210Uu4
    public final void accept(Object obj) {
        C20057313Tc c20057313Tc = (C20057313Tc) obj;
        String str = SnapShotPlayer.LJIIIZ;
        Intrinsics.checkNotNull(str);
        GoldBoosterKtxKt.LIZ(new SnapShotPlayer$playStatus$1("onRender", str));
        if (SurfaceSnapShotAB.LIZIZ()) {
            C1259950imc c1259950imc = C997103oM.LIZ;
            c1259950imc.LJ(System.currentTimeMillis() - c1259950imc.LJIIIIZZ, "snapshot_feed_total");
        }
        C1296000jil.LIZIZ(true, null, System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ, 2);
        String str2 = c20057313Tc.LIZIZ;
        C20091713ce c20091713ce = C20091713ce.LJIJI;
        c20091713ce.LIZ.LIZLLL(str2, SnapShotPlayer.LJIIJ);
        c20091713ce.LIZJ.LIZLLL(str2, SnapShotPlayer.LJIIJJI);
        c20091713ce.LJII.LIZLLL(str2, SnapShotPlayer.LJIIL);
    }
}
