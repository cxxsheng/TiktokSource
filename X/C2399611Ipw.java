package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.experiment.NewUserFirstLaunchOptAB;

@ABKey("live_init_anr_entrance_fix")
/* renamed from: X.1Ipw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2399611Ipw {
    public static final C2399621Ipx LIZ;

    static {
        C2399621Ipx c2399621Ipx = new C2399621Ipx();
        if (NewUserFirstLaunchOptAB.LIZIZ()) {
            c2399621Ipx = new C2399621Ipx();
            c2399621Ipx.LJIILL();
            c2399621Ipx.LJJ();
            c2399621Ipx.LJJI();
            c2399621Ipx.LJIJ();
            c2399621Ipx.LJIIL();
            c2399621Ipx.LJIIJ();
            c2399621Ipx.LJIIJJI();
            c2399621Ipx.LJIILJJIL();
            c2399621Ipx.LJIILIIL();
            c2399621Ipx.LJIILLIIL();
            c2399621Ipx.LJIJI();
            c2399621Ipx.LJIIZILJ();
            c2399621Ipx.LJIJJ();
            c2399621Ipx.LJIL();
            c2399621Ipx.LJIJJLI();
        } else {
            C2399621Ipx c2399621Ipx2 = (C2399621Ipx) ABManager.getInstance().getValueSafely(true, "live_init_anr_entrance_fix", 31744, C2399621Ipx.class, c2399621Ipx);
            if (c2399621Ipx2 != null) {
                c2399621Ipx = c2399621Ipx2;
            }
        }
        LIZ = c2399621Ipx;
    }
}
