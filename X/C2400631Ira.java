package X;

import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ira, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2400631Ira extends AbstractC2400661Ird {
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ = 2;

    @Override // X.AbstractC2400661Ird, X.InterfaceC1920907Xo
    public final int LJ() {
        return 0;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJFF() {
        return 0;
    }

    @Override // X.InterfaceC1920907Xo
    public final String LJIIL() {
        return "sslocal://webcast_dispatch/AnchorPerfWidget/open";
    }

    @Override // X.AbstractC2400661Ird, X.InterfaceC1920907Xo
    public final int LJII() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJIIJJI() {
        return this.LJ;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJIILLIIL() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LIZ() {
        InterfaceC1920907Xo.LIZ.getClass();
        return 2;
    }

    @Override // X.InterfaceC1920907Xo
    public final Map<String, String> getLogParams() {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("suggest_key", "net_with_temp"), TuplesKt.to("suggest_type", "performance"));
    }

    @Override // X.InterfaceC1920907Xo
    public final InterfaceC1920907Xo LJIILIIL(C06B8 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C07XG) {
            int i = this.LIZLLL;
            if (i == R.drawable.__res_0x7f0871f0) {
                return new C2400581IrV();
            }
            if (i == R.drawable.__res_0x7f0871ef) {
                return new C2400571IrU();
            }
        } else if (event instanceof C07XJ) {
            int i2 = this.LIZJ;
            if (i2 == R.drawable.__res_0x7f0871ed) {
                return new C2400531IrQ();
            }
            if (i2 == R.drawable.__res_0x7f0871ec) {
                return new C2400501IrN();
            }
        } else {
            if (event instanceof C07XO) {
                return new C2400631Ira(((C07XO) event).LIZ(), this.LIZLLL);
            }
            if (event instanceof C07XP) {
                return new C2400631Ira(this.LIZJ, ((C07XP) event).LIZ());
            }
            if (event instanceof C07XN) {
                return new C2400611IrY(((C07XN) event).LIZ(), this.LIZJ, this.LIZLLL);
            }
            if (event instanceof C07XM) {
                return ((C07XM) event).LIZJ(this);
            }
            if (event instanceof C1919607Xb) {
                return new C1919907Xe(this);
            }
        }
        return this;
    }

    public C2400631Ira(int i, int i2) {
        this.LIZJ = i;
        this.LIZLLL = i2;
    }
}
