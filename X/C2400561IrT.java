package X;

import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IrT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2400561IrT extends AbstractC2400641Irb {
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;

    @Override // X.AbstractC2400641Irb, X.InterfaceC1920907Xo
    public final void LIZIZ() {
    }

    @Override // X.AbstractC2400641Irb, X.InterfaceC1920907Xo
    public final int LJIIIIZZ() {
        return 0;
    }

    @Override // X.AbstractC2400641Irb, X.InterfaceC1920907Xo
    public final String getSchema() {
        return "sslocal://webcast_dispatch/AnchorPerfWidget/open";
    }

    @Override // X.AbstractC2400641Irb, X.InterfaceC1920907Xo
    public final int LJII() {
        return this.LIZJ;
    }

    @Override // X.AbstractC2400641Irb, X.InterfaceC1920907Xo
    public final String getDescription() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1920907Xo
    public final int getPriority() {
        return this.LIZIZ;
    }

    public C2400561IrT() {
        C2400541IrR.LIZ.getClass();
        this.LIZIZ = C2400541IrR.LJ;
        this.LIZJ = R.drawable.__res_0x7f0871f0;
        this.LIZLLL = "设备发热明显";
    }

    @Override // X.InterfaceC1920907Xo
    public final Map<String, String> getLogParams() {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("suggest_key", "perf_temp_serious"), TuplesKt.to("suggest_type", "performance"));
    }

    @Override // X.AbstractC2400641Irb
    public final InterfaceC1920907Xo LJIJJ(C06B8 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C07XK) {
            return new C2400581IrV();
        }
        if (event instanceof C1919707Xc) {
            return new C2400581IrV();
        }
        if (event instanceof C07XW) {
            return new C2400571IrU();
        }
        if (event instanceof C07XX) {
            return new C2400551IrS();
        }
        return this;
    }
}
