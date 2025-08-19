package X;

import X.C0ZEP;
import com.ss.ugc.android.cachalot.common.monitor.event.BaseMonitorEvent;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZEP, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0ZEP<T extends C0ZEP<T>> extends BaseMonitorEvent<T> {
    public final String LJII;
    public String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final String LJIILL;

    @Override // com.ss.ugc.android.cachalot.common.monitor.event.BaseMonitorEvent
    public final Map<String, Object> LIZIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("card_data_id", this.LJIILL);
        linkedHashMap.put("card_render_id", this.LJIIL);
        return linkedHashMap;
    }

    @Override // com.ss.ugc.android.cachalot.common.monitor.event.BaseMonitorEvent
    public Map<String, Object> LIZ() {
        Map<String, Object> mapLIZ = super.LIZ();
        mapLIZ.put("framework_id", this.LJII);
        mapLIZ.put("container_id", this.LJIIIIZZ);
        mapLIZ.put("card_data_type", this.LJIIIZ);
        mapLIZ.put("card_render_type", this.LJIIJ);
        mapLIZ.put("card_render_sub_type", this.LJIIJJI);
        mapLIZ.put("status_code", this.LJIILIIL);
        mapLIZ.put("error_code", this.LJIILJJIL);
        return mapLIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0ZEP(String businessId) {
        super("cachalot_error", businessId, 1128, null);
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        this.LJII = "";
        this.LJIIIIZZ = "";
        this.LJIIIZ = "";
        this.LJIIJ = "";
        this.LJIIJJI = "";
        this.LJIIL = "";
        this.LJIILIIL = "";
        this.LJIILJJIL = "";
        this.LJIILL = "";
    }
}
