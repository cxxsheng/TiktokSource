package X;

import com.ss.ugc.android.cachalot.core.CachalotContext;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZEL, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZEL extends C0ZEP<C0ZEL> {
    public String LJIILLIIL;
    public String LJIIZILJ;

    @Override // X.C0ZEP, com.ss.ugc.android.cachalot.common.monitor.event.BaseMonitorEvent
    public final Map<String, Object> LIZ() {
        Map<String, Object> mapLIZ = super.LIZ();
        mapLIZ.put("type", this.LJIILLIIL);
        mapLIZ.put("module", this.LJIIZILJ);
        return mapLIZ;
    }

    public final void LIZLLL() {
        Function1<? super Runnable, Unit> function1;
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
    public C0ZEL(String businessId) {
        super(businessId);
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        this.LJIILLIIL = "";
        this.LJIIZILJ = "";
    }
}
