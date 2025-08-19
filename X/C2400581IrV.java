package X;

import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IrV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2400581IrV extends AbstractC2400641Irb {
    public final int LIZIZ;
    public final int LIZJ;

    @Override // X.AbstractC2400641Irb, X.InterfaceC1920907Xo
    public final int LJII() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1920907Xo
    public final int getPriority() {
        return this.LIZIZ;
    }

    public C2400581IrV() {
        C2400541IrR.LIZ.getClass();
        this.LIZIZ = C2400541IrR.LIZJ;
        this.LIZJ = R.drawable.__res_0x7f0871f0;
    }

    @Override // X.InterfaceC1920907Xo
    public final Map<String, String> getLogParams() {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("suggest_key", "perf_warm_icon"), TuplesKt.to("suggest_type", "performance"));
    }

    @Override // X.AbstractC2400641Irb
    public final InterfaceC1920907Xo LJIJJ(C06B8 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C07XM) {
            return ((C07XM) event).LIZJ(this);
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
