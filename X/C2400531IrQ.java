package X;

import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IrQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2400531IrQ extends AbstractC2400591IrW {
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

    public C2400531IrQ() {
        C2400541IrR.LIZ.getClass();
        this.LIZIZ = C2400541IrR.LIZJ;
        this.LIZJ = R.drawable.__res_0x7f0871ed;
    }

    @Override // X.InterfaceC1920907Xo
    public final Map<String, String> getLogParams() {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("suggest_key", "net_poor_icon"), TuplesKt.to("suggest_type", "performance"));
    }

    @Override // X.AbstractC2400591IrW
    public final InterfaceC1920907Xo LJIJJ(C06B8 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C07XM) {
            return ((C07XM) event).LIZJ(this);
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
