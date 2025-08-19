package X;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IrJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2400461IrJ extends AbstractC2400651Irc {
    public final int LIZIZ;

    @Override // X.InterfaceC1920907Xo
    public final int getPriority() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC2400651Irc, X.InterfaceC1920907Xo
    public final int LJIIIZ() {
        return C1481420oXp.LIZ();
    }

    public C2400461IrJ() {
        C2400541IrR.LIZ.getClass();
        this.LIZIZ = C2400541IrR.LIZJ;
    }

    @Override // X.InterfaceC1920907Xo
    public final Map<String, String> getLogParams() {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("suggest_key", "perf_mute_error_icon"), TuplesKt.to("suggest_type", "performance"));
    }

    @Override // X.AbstractC2400651Irc
    public final InterfaceC1920907Xo LJIJJ(C06B8 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C07XM) {
            return ((C07XM) event).LIZJ(this);
        }
        if (event instanceof C07XQ) {
            return new C2400471IrK();
        }
        if (event instanceof C07XR) {
            return new C2400451IrI();
        }
        return this;
    }
}
