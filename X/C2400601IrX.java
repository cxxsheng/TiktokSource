package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IrX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2400601IrX implements InterfaceC1920907Xo {
    public final int LIZIZ;
    public final int LIZJ;

    @Override // X.InterfaceC1920907Xo
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC1920907Xo
    public final boolean LIZJ() {
        return false;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJ() {
        return 0;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJFF() {
        return 8;
    }

    @Override // X.InterfaceC1920907Xo
    public final String LJI() {
        return "#00FFFFFF";
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJIIIIZZ() {
        return 4;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJIIJ() {
        return 0;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJIIJJI() {
        return 2;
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
    public final int LJIILLIIL() {
        return 0;
    }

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

    @Override // X.InterfaceC1920907Xo
    public final String getBgColor() {
        return "#3d000000";
    }

    @Override // X.InterfaceC1920907Xo
    public final String getDescription() {
        return "";
    }

    @Override // X.InterfaceC1920907Xo
    public final String getSchema() {
        return "";
    }

    @Override // X.InterfaceC1920907Xo
    public final String getTextColor() {
        return "#ffffff";
    }

    @Override // X.InterfaceC1920907Xo
    public final int getPriority() {
        C2400541IrR c2400541IrR = C2400541IrR.LIZ;
        return 0;
    }

    @Override // X.InterfaceC1920907Xo
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJII() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJIIIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LIZ() {
        InterfaceC1920907Xo.LIZ.getClass();
        return 2;
    }

    @Override // X.InterfaceC1920907Xo
    public final Map<String, String> getLogParams() {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("suggest_key", "mic_with_temp"), TuplesKt.to("suggest_type", "performance"));
    }

    @Override // X.InterfaceC1920907Xo
    public final InterfaceC1920907Xo LJIILIIL(C06B8 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C07XE) {
            int i = this.LIZJ;
            if (i == R.drawable.__res_0x7f0871f0) {
                return new C2400581IrV();
            }
            if (i == R.drawable.__res_0x7f0871ef) {
                return new C2400571IrU();
            }
        } else if (event instanceof C07XJ) {
            int i2 = this.LIZIZ;
            if (i2 == R.drawable.__res_0x7f0871ea) {
                return new C2400471IrK();
            }
            if (i2 == C1481420oXp.LIZ()) {
                return new C2400461IrJ();
            }
        } else {
            if (event instanceof C07XN) {
                return new C2400601IrX(((C07XN) event).LIZ(), this.LIZJ);
            }
            if (event instanceof C07XP) {
                return new C2400601IrX(this.LIZIZ, ((C07XP) event).LIZ());
            }
            if (event instanceof C07XO) {
                return new C2400611IrY(this.LIZIZ, ((C07XO) event).LIZ(), this.LIZJ);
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

    public C2400601IrX(int i, int i2) {
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
