package X;

import X.C0ZEO;
import com.ss.ugc.android.cachalot.common.monitor.event.BaseMonitorEvent;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZEO, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0ZEO<T extends C0ZEO<T>> extends BaseMonitorEvent<T> {
    public final Lazy LJII;

    @Override // com.ss.ugc.android.cachalot.common.monitor.event.BaseMonitorEvent
    public Map<String, Object> LIZJ() {
        Map<String, Object> mapLIZJ = super.LIZJ();
        mapLIZJ.put("total_duration", Long.valueOf(C900700ZEz.LIZ((C900700ZEz) this.LJII.getValue())));
        return mapLIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0ZEO(String businessId, int i, CachalotContext cachalotContext) {
        super("cachalot_container_parse_duration", businessId, i, cachalotContext);
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(645));
    }
}
