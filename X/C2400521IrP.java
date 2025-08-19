package X;

import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IrP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2400521IrP extends AbstractC2400591IrW {
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;

    @Override // X.AbstractC2400591IrW, X.InterfaceC1920907Xo
    public final void LIZIZ() {
    }

    @Override // X.AbstractC2400591IrW, X.InterfaceC1920907Xo
    public final int LJIIIIZZ() {
        return 0;
    }

    @Override // X.AbstractC2400591IrW, X.InterfaceC1920907Xo
    public final String getSchema() {
        return "sslocal://webcast_dispatch/AnchorPerfWidget/open";
    }

    @Override // X.AbstractC2400591IrW, X.InterfaceC1920907Xo
    public final int LJIILLIIL() {
        return this.LIZJ;
    }

    @Override // X.AbstractC2400591IrW, X.InterfaceC1920907Xo
    public final String getDescription() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1920907Xo
    public final int getPriority() {
        return this.LIZIZ;
    }

    public C2400521IrP() {
        C2400541IrR.LIZ.getClass();
        this.LIZIZ = C2400541IrR.LJ;
        this.LIZJ = R.drawable.__res_0x7f0871ed;
        this.LIZLLL = "当前网络卡顿";
    }

    @Override // X.InterfaceC1920907Xo
    public final Map<String, String> getLogParams() {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("suggest_key", "perf_net_slow"), TuplesKt.to("suggest_type", "performance"));
    }

    @Override // X.AbstractC2400591IrW
    public final InterfaceC1920907Xo LJIJJ(C06B8 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C07XH) {
            return new C2400531IrQ();
        }
        if (event instanceof C1919707Xc) {
            return new C2400531IrQ();
        }
        if (event instanceof C07XS) {
            return new C2400501IrN();
        }
        if (event instanceof C07XT) {
            return new C2400511IrO();
        }
        return this;
    }
}
