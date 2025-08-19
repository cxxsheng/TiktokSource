package X;

import X.C0ZEN;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZEN, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0ZEN<T extends C0ZEN<T>> extends C0ZEO<T> {
    public String LJIIIIZZ;
    public String LJIIIZ;
    public final String LJIIJ;
    public final int LJIIJJI;

    @Override // X.C0ZEO, com.ss.ugc.android.cachalot.common.monitor.event.BaseMonitorEvent
    public Map<String, Object> LIZJ() {
        Map<String, Object> mapLIZJ = super.LIZJ();
        mapLIZJ.put("card_count", Integer.valueOf(this.LJIIJJI));
        return mapLIZJ;
    }

    @Override // com.ss.ugc.android.cachalot.common.monitor.event.BaseMonitorEvent
    public Map<String, Object> LIZ() {
        Map<String, Object> mapLIZ = super.LIZ();
        mapLIZ.put("container_id", this.LJIIIIZZ);
        mapLIZ.put("status_code", this.LJIIIZ);
        mapLIZ.put("error_code", this.LJIIJ);
        return mapLIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0ZEN(String businessId, CachalotContext cachalotContext) {
        super(businessId, 1128, cachalotContext);
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        this.LJIIIIZZ = "";
        this.LJIIIZ = "";
        this.LJIIJ = "";
        this.LJIIJJI = -1;
    }
}
