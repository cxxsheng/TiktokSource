package X;

import com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tyP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1690100tyP extends AbsPreviewListenerPresenterV2 {
    @Override // X.C1CZ5
    public void LJLJJI(C1670160tSF params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2
    public final boolean LJJJJIZL() {
        if (C1693080u3D.LJIILL(this.h) && !C1693090u3E.LJJ(this.h)) {
            return true;
        }
        if ((C1692470u2E.LJ(this.h) && !C1693090u3E.LJFF(this.h)) || C1693080u3D.LJIILJJIL(this.h)) {
            return true;
        }
        if (C1693080u3D.LJIILIIL(this.h) && !C1693090u3E.LJIJI(this.h)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2
    public final boolean LJJJJJL() {
        if (!C1692470u2E.LJI(this.h) && !C1690800tzX.LIZJ(this.h) && !C1692480u2F.LIZIZ(this.h)) {
            if (C1693080u3D.LJIILIIL(this.h) && !C1693090u3E.LJIJ(this.h)) {
                return true;
            }
            return false;
        }
        return true;
    }
}
