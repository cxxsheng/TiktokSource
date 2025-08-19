package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18NG, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18NG {
    public final C18NI LIZ;
    public final List<AbstractC21287518Cg> LIZIZ;
    public final List<AbstractC21288118Cm> LIZJ;

    public final void LIZ(AbstractC21288118Cm tracePoint) {
        Intrinsics.checkNotNullParameter(tracePoint, "tracePoint");
        ((ArrayList) this.LIZJ).add(tracePoint);
    }

    public final void LIZIZ(Map<String, Object> dataMap) {
        Intrinsics.checkNotNullParameter(dataMap, "dataMap");
        C18NI c18ni = this.LIZ;
        c18ni.getClass();
        dataMap.put("splash_id", c18ni.LIZLLL);
        dataMap.put("creative_id", Long.valueOf(c18ni.LJ));
        dataMap.put("splash_ad_type", Integer.valueOf(c18ni.LJFF));
        dataMap.put("ad_load_type", Integer.valueOf(c18ni.LJI));
        dataMap.put("is_cold_start", Boolean.valueOf(c18ni.LIZ));
        dataMap.put("splash_show_type", Integer.valueOf(c18ni.LJII));
        dataMap.put("is_realtime", Boolean.valueOf(c18ni.LIZIZ));
        dataMap.put("is_realtime_check", Boolean.valueOf(c18ni.LIZJ));
        for (AbstractC21287518Cg abstractC21287518Cg : this.LIZIZ) {
            List<AbstractC21288118Cm> traceList = this.LIZJ;
            abstractC21287518Cg.getClass();
            Intrinsics.checkNotNullParameter(traceList, "traceList");
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) traceList).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (abstractC21287518Cg.LIZIZ((AbstractC21288118Cm) next)) {
                    arrayList.add(next);
                }
            }
            if (!arrayList.isEmpty()) {
                abstractC21287518Cg.LIZ(arrayList, dataMap);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C18NG(C18NI traceParams, List<? extends AbstractC21287518Cg> traceInterceptors) {
        Intrinsics.checkNotNullParameter(traceParams, "traceParams");
        Intrinsics.checkNotNullParameter(traceInterceptors, "traceInterceptors");
        this.LIZ = traceParams;
        this.LIZIZ = traceInterceptors;
        this.LIZJ = new ArrayList();
    }
}
