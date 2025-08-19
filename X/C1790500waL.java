package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.pizza_impl.component.PzComponent;
import com.ss.android.ugc.aweme.pizza_impl.context.PzContextManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0waL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1790500waL implements InterfaceC1790640waZ {
    public int LIZ;
    public int LIZIZ = 5000;
    public List<C1790020wZZ> LIZJ;
    public List<C1790020wZZ> LIZLLL;

    @Override // X.InterfaceC1790810waq
    public final boolean LJI() {
        return false;
    }

    @Override // X.InterfaceC1790810waq
    public final void LIZJ(C1790480waJ model) {
        Object obj;
        int iDoubleValue;
        int iDoubleValue2;
        Double d;
        Double d2;
        Intrinsics.checkNotNullParameter(model, "model");
        Map<Object, Object> mapLIZ = model.LIZ();
        Object obj2 = null;
        if (mapLIZ != null) {
            obj = mapLIZ.get("count_limit");
        } else {
            obj = null;
        }
        if ((obj instanceof Double) && (d2 = (Double) obj) != null) {
            iDoubleValue = (int) d2.doubleValue();
        } else {
            iDoubleValue = 5;
        }
        this.LIZ = iDoubleValue;
        Map<Object, Object> mapLIZ2 = model.LIZ();
        if (mapLIZ2 != null) {
            obj2 = mapLIZ2.get("threshold");
        }
        if ((obj2 instanceof Double) && (d = (Double) obj2) != null) {
            iDoubleValue2 = (int) d.doubleValue();
        } else {
            iDoubleValue2 = 5000;
        }
        this.LIZIZ = iDoubleValue2;
        this.LIZJ = model.LIZLLL();
        this.LIZLLL = model.LIZIZ();
    }

    @Override // X.InterfaceC1790640waZ
    public final boolean LIZIZ(InterfaceC1791130wbM pzEngine, InterfaceC1790950wb4 component) {
        boolean z;
        Object obj;
        int iDoubleValue;
        String str;
        String str2;
        Double d;
        Map<Object, Object> mapLIZ;
        Intrinsics.checkNotNullParameter(pzEngine, "pzEngine");
        Intrinsics.checkNotNullParameter(component, "component");
        List<C1790020wZZ> list = this.LIZJ;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C1790600waV.LIZ.LJI("PzSameTimeShowLimit", "strategy scope is empty");
            return true;
        }
        PzComponent pzComponent = (PzComponent) component;
        C1790490waK c1790490waK = pzComponent.LIZJ;
        if (c1790490waK != null && (mapLIZ = c1790490waK.LIZ()) != null) {
            obj = mapLIZ.get("same_show_priority");
        } else {
            obj = null;
        }
        if ((obj instanceof Double) && (d = (Double) obj) != null) {
            iDoubleValue = (int) d.doubleValue();
        } else {
            iDoubleValue = 0;
        }
        if (iDoubleValue > this.LIZIZ) {
            return true;
        }
        List<String> listLJII = pzComponent.LJII();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList<WeakReference<PzComponent>> copyOnWriteArrayList = PzContextManager.LIZ;
        List<C1790020wZZ> listEmptyList = this.LIZLLL;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        Iterator it = ((ArrayList) PzContextManager.LIZIZ(pzEngine, list, listEmptyList)).iterator();
        while (it.hasNext()) {
            PzComponent pzComponent2 = (PzComponent) it.next();
            C1790700waf c1790700waf = pzComponent2.LIZLLL;
            if (c1790700waf != null) {
                str = c1790700waf.LIZ;
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(str, "show")) {
                C1790700waf c1790700waf2 = pzComponent2.LIZLLL;
                if (c1790700waf2 != null) {
                    str2 = c1790700waf2.LIZ;
                } else {
                    str2 = null;
                }
                if (!Intrinsics.areEqual(str2, "consume")) {
                    continue;
                }
            }
            if (listLJII != null && listLJII.equals(pzComponent2.LJII())) {
                return true;
            }
            arrayList.add(pzComponent2.id());
            List<String> listLJII2 = pzComponent2.LJII();
            if (listLJII2 == null) {
                listLJII2 = CollectionsKt__CollectionsKt.emptyList();
            }
            linkedHashSet.add(listLJII2);
        }
        if (linkedHashSet.size() < this.LIZ) {
            return true;
        }
        C1790600waV c1790600waV = C1790600waV.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current show components:");
        sb.append(arrayList);
        sb.append(", limit:");
        sb.append(this.LIZ);
        sb.append('.');
        c1790600waV.LIZJ("PzSameTimeShowLimit", StringBuilderCache.release(sb));
        return false;
    }
}
