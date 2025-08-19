package X;

import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IrN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2400501IrN extends AbstractC2400591IrW {
    public final int LIZIZ;
    public final int LIZJ;

    @Override // X.AbstractC2400591IrW, X.InterfaceC1920907Xo
    public final int LJIILLIIL() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1920907Xo
    public final int getPriority() {
        return this.LIZIZ;
    }

    public C2400501IrN() {
        C2400541IrR.LIZ.getClass();
        this.LIZIZ = C2400541IrR.LIZJ;
        this.LIZJ = R.drawable.__res_0x7f0871ec;
    }

    @Override // X.InterfaceC1920907Xo
    public final Map<String, String> getLogParams() {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("suggest_key", "net_error_icon"), TuplesKt.to("suggest_type", "performance"));
    }

    @Override // X.AbstractC2400591IrW
    public final InterfaceC1920907Xo LJIJJ(C06B8 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C07XM) {
            return ((C07XM) event).LIZJ(this);
        }
        if (event instanceof C07XU) {
            return new C2400531IrQ();
        }
        if (event instanceof C07XV) {
            return new C2400521IrP();
        }
        return this;
    }
}
