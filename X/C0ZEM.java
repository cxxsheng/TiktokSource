package X;

import com.ss.ugc.android.cachalot.core.CachalotContext;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZEM, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZEM extends C0ZEN<C0ZEM> {
    public final Lazy LJIIL;

    @Override // X.C0ZEN, com.ss.ugc.android.cachalot.common.monitor.event.BaseMonitorEvent
    public final Map<String, Object> LIZ() {
        Map<String, Object> mapLIZ = super.LIZ();
        mapLIZ.put("reuse", 0);
        return mapLIZ;
    }

    @Override // X.C0ZEN, X.C0ZEO, com.ss.ugc.android.cachalot.common.monitor.event.BaseMonitorEvent
    public final Map<String, Object> LIZJ() {
        Map<String, Object> mapLIZJ = super.LIZJ();
        mapLIZJ.put("parse_duration", Long.valueOf(C900700ZEz.LIZ((C900700ZEz) this.LJIIL.getValue())));
        return mapLIZJ;
    }

    public final void LIZLLL() {
        Function1<? super Runnable, Unit> function1;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((C900700ZEz) this.LJIIL.getValue()).LIZIZ = jCurrentTimeMillis;
        ((C900700ZEz) this.LJII.getValue()).LIZIZ = jCurrentTimeMillis;
        CachalotContext cachalotContext = this.LIZLLL;
        if (cachalotContext != null) {
            function1 = cachalotContext.LJIIIIZZ;
        } else {
            function1 = null;
        }
        C0ZEV c0zev = new C0ZEV(this);
        if (function1 != null) {
            function1.invoke(c0zev);
        } else {
            c0zev.run();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0ZEM(CachalotContext context, String businessId) {
        super(businessId, context);
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(647));
    }
}
