package X;

import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IrY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2400611IrY extends AbstractC2400661Ird {
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF = 3;

    @Override // X.AbstractC2400661Ird, X.InterfaceC1920907Xo
    public final int LJ() {
        return 0;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJFF() {
        return 0;
    }

    @Override // X.AbstractC2400661Ird, X.InterfaceC1920907Xo
    public final int LJIIJ() {
        return 0;
    }

    @Override // X.InterfaceC1920907Xo
    public final String LJIIL() {
        return "sslocal://webcast_dispatch/AnchorPerfWidget/open";
    }

    @Override // X.AbstractC2400661Ird, X.InterfaceC1920907Xo
    public final int LJII() {
        return this.LJ;
    }

    @Override // X.AbstractC2400661Ird, X.InterfaceC1920907Xo
    public final int LJIIIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJIIJJI() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJIILLIIL() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LIZ() {
        InterfaceC1920907Xo.LIZ.getClass();
        return 2;
    }

    @Override // X.InterfaceC1920907Xo
    public final Map<String, String> getLogParams() {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("suggest_key", "mic_net_temp"), TuplesKt.to("suggest_type", "performance"));
    }

    @Override // X.InterfaceC1920907Xo
    public final InterfaceC1920907Xo LJIILIIL(C06B8 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C07XG) {
            return new C2400601IrX(this.LIZJ, this.LJ);
        }
        if (event instanceof C07XJ) {
            return new C2400621IrZ(this.LIZJ, this.LIZLLL);
        }
        if (event instanceof C07XE) {
            return new C2400631Ira(this.LIZLLL, this.LJ);
        }
        if (!(event instanceof C07XR) && !(event instanceof C07XQ)) {
            if (!(event instanceof C2400481IrL) && !(event instanceof C2400491IrM)) {
                if (!(event instanceof C07XT) && !(event instanceof C07XS)) {
                    if (!(event instanceof C07XV) && !(event instanceof C07XU)) {
                        if (!(event instanceof C07XZ) && !(event instanceof C07XY)) {
                            if (!(event instanceof C07XX) && !(event instanceof C07XW)) {
                                if (event instanceof C07XM) {
                                    return ((C07XM) event).LIZJ(this);
                                }
                                if (event instanceof C1919607Xb) {
                                    return new C1919907Xe(this);
                                }
                                return this;
                            }
                            return new C2400611IrY(this.LIZJ, this.LIZLLL, R.drawable.__res_0x7f0871ef);
                        }
                        return new C2400611IrY(this.LIZJ, this.LIZLLL, R.drawable.__res_0x7f0871f0);
                    }
                    return new C2400611IrY(this.LIZJ, R.drawable.__res_0x7f0871ed, this.LJ);
                }
                return new C2400611IrY(this.LIZJ, R.drawable.__res_0x7f0871ec, this.LJ);
            }
            return new C2400611IrY(C1481420oXp.LIZ(), this.LIZLLL, this.LJ);
        }
        return new C2400611IrY(R.drawable.__res_0x7f0871ea, this.LIZLLL, this.LJ);
    }

    public C2400611IrY(int i, int i2, int i3) {
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
    }
}
