package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IrW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public abstract class AbstractC2400591IrW implements InterfaceC1920907Xo {
    @Override // X.InterfaceC1920907Xo
    public void LIZIZ() {
    }

    @Override // X.InterfaceC1920907Xo
    public final boolean LIZJ() {
        return false;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJ() {
        return 8;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJFF() {
        return 0;
    }

    @Override // X.InterfaceC1920907Xo
    public final String LJI() {
        return "#00FFFFFF";
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJII() {
        return 0;
    }

    @Override // X.InterfaceC1920907Xo
    public int LJIIIIZZ() {
        return 4;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJIIIZ() {
        return 0;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJIIJ() {
        return 8;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJIIJJI() {
        return 1;
    }

    @Override // X.InterfaceC1920907Xo
    public final String LJIIL() {
        return "sslocal://webcast_dispatch/AnchorPerfWidget/open";
    }

    @Override // X.InterfaceC1920907Xo
    public final Integer LJIILJJIL() {
        return null;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJIILL() {
        return 8;
    }

    @Override // X.InterfaceC1920907Xo
    public abstract int LJIILLIIL();

    @Override // X.InterfaceC1920907Xo
    public final ImageModel LJIIZILJ() {
        return null;
    }

    @Override // X.InterfaceC1920907Xo
    public final ImageModel LJIJ() {
        return null;
    }

    @Override // X.InterfaceC1920907Xo
    public final String LJIJI() {
        return "#80FFFFFF";
    }

    public abstract InterfaceC1920907Xo LJIJJ(C06B8 c06b8);

    @Override // X.InterfaceC1920907Xo
    public final String getBgColor() {
        return "#3d000000";
    }

    @Override // X.InterfaceC1920907Xo
    public String getDescription() {
        return "";
    }

    @Override // X.InterfaceC1920907Xo
    public String getSchema() {
        return "";
    }

    @Override // X.InterfaceC1920907Xo
    public final String getTextColor() {
        return "#ffffff";
    }

    @Override // X.InterfaceC1920907Xo
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1920907Xo
    public final int LIZ() {
        InterfaceC1920907Xo.LIZ.getClass();
        return 2;
    }

    @Override // X.InterfaceC1920907Xo
    public final InterfaceC1920907Xo LJIILIIL(C06B8 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C07XG) {
            return new C1920107Xg();
        }
        if (!(event instanceof C07XQ) && !(event instanceof C07XR)) {
            if (!(event instanceof C2400491IrM) && !(event instanceof C2400481IrL)) {
                if (!(event instanceof C07XW) && !(event instanceof C07XX)) {
                    if (!(event instanceof C07XY) && !(event instanceof C07XZ)) {
                        if (event instanceof C1919607Xb) {
                            return new C1919907Xe(this);
                        }
                        return LJIJJ(event);
                    }
                    return new C2400631Ira(LJIILLIIL(), R.drawable.__res_0x7f0871f0);
                }
                return new C2400631Ira(LJIILLIIL(), R.drawable.__res_0x7f0871ef);
            }
            return new C2400621IrZ(C1481420oXp.LIZ(), LJIILLIIL());
        }
        return new C2400621IrZ(R.drawable.__res_0x7f0871ea, LJIILLIIL());
    }
}
