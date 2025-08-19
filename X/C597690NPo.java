package X;

import com.bytedance.android.window.shop.home.tab.WindowHybridTabViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NPo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C597690NPo {
    public final WindowHybridTabViewModel LIZ;
    public final List<AbstractC597700NPp> LIZIZ;
    public Map<String, ? extends Object> LIZJ;
    public final List<AbstractC597700NPp> LIZLLL;
    public final ConcurrentHashMap<Long, List<AbstractC597700NPp>> LJ;
    public final ConcurrentHashMap<Long, Long> LJFF;

    public final void onNewEvent(AbstractC597700NPp event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ArrayList arrayList = (ArrayList) this.LIZIZ;
        if (arrayList.size() >= 50) {
            arrayList.clear();
        }
        ((ArrayList) this.LIZIZ).add(event);
    }

    public C597690NPo(WindowHybridTabViewModel hybridTabVm) {
        Intrinsics.checkNotNullParameter(hybridTabVm, "hybridTabVm");
        this.LIZ = hybridTabVm;
        this.LIZIZ = new ArrayList();
        this.LIZLLL = new ArrayList();
        this.LJ = new ConcurrentHashMap<>();
        this.LJFF = new ConcurrentHashMap<>();
    }

    public static Map LIZ(List list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Map<String, Object> mapLIZ = ((AbstractC597700NPp) it.next()).LIZ();
            if (!mapLIZ.isEmpty()) {
                linkedHashMap.putAll(mapLIZ);
            }
        }
        return linkedHashMap;
    }

    public final void LIZJ(Long l, List list) {
        if (l != null) {
            l.longValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof C597710NPq) {
                    arrayList.add(obj);
                }
            }
            C597710NPq c597710NPq = (C597710NPq) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
            if (c597710NPq != null) {
                this.LJFF.put(Long.valueOf(c597710NPq.LJ), l);
            }
        }
    }

    public final Map LIZIZ(Long l, List list) {
        Long l2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC597700NPp abstractC597700NPp = (AbstractC597700NPp) it.next();
            linkedHashMap.put(abstractC597700NPp.LIZ, Long.valueOf(abstractC597700NPp.LIZIZ));
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Map<String, Object> mapLIZIZ = ((AbstractC597700NPp) it2.next()).LIZIZ();
            if (!mapLIZIZ.isEmpty()) {
                linkedHashMap.putAll(mapLIZIZ);
            }
        }
        if (l != null && (l2 = this.LJFF.get(l)) != null) {
            linkedHashMap.put("t_last_render_end", l2);
        }
        return linkedHashMap;
    }
}
