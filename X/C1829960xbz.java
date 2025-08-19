package X;

import com.bytedance.android.ec.yata.common.protocol.Strategy;
import com.bytedance.android.ec.yata.store.core.YataStoreData;
import com.bytedance.android.ec.yata.view.render.controller.manager.exposure.AbsExposureHelper;
import com.bytedance.android.ec.yata.view.render.controller.manager.exposure.ViewExposureManager;
import com.bytedance.android.ec.yata.view.render.tree.RenderTreeManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0xbz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1829960xbz implements C0E7C {
    public final /* synthetic */ RenderTreeManager LIZ;
    public final /* synthetic */ C0E7C LIZIZ;
    public final /* synthetic */ YataStoreData LIZJ;
    public final /* synthetic */ C0E6W LIZLLL;

    @Override // X.C0E7C
    public final void LIZ(C0E7E c0e7e) {
        C0E7C c0e7c = this.LIZIZ;
        if (c0e7c != null) {
            c0e7c.LIZ(c0e7e);
        }
    }

    @Override // X.C0E7C
    public final void LIZIZ(C0E7E c0e7e) {
        C0E7C c0e7c = this.LIZIZ;
        if (c0e7c != null) {
            c0e7c.LIZIZ(c0e7e);
        }
        this.LIZ.LIZIZ.LIZIZ(this.LIZJ);
    }

    @Override // X.C0E7C
    public final void LIZJ(C0E7E c0e7e) {
        Map map;
        boolean zBooleanValue;
        Boolean bool;
        C0E7C c0e7c = this.LIZIZ;
        if (c0e7c != null) {
            c0e7c.LIZJ(c0e7e);
        }
        ViewExposureManager viewExposureManager = this.LIZ.LIZIZ;
        YataStoreData yataStoreData = this.LIZJ;
        Map<String, List<C0E77>> map2 = this.LIZLLL.LIZLLL;
        C1829980xc1 c1829980xc1 = viewExposureManager.LIZ;
        if (c1829980xc1 != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry<String, List<C0E77>> entry : map2.entrySet()) {
                String key = entry.getKey();
                List<C0E77> value = entry.getValue();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
                Iterator<T> it = value.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C0E6Y) it.next()).getKey());
                }
                if (!c1829980xc1.LIZJ.LJIILJJIL.LJI) {
                    map = (Map) ((LinkedHashMap) c1829980xc1.LIZ).get(key);
                } else {
                    map = null;
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10)), 16));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (map != null && (bool = (Boolean) map.get(next)) != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    linkedHashMap3.put(next, Boolean.valueOf(zBooleanValue));
                }
                Map mutableMap = MapsKt__MapsKt.toMutableMap(linkedHashMap3);
                linkedHashMap.put(key, mutableMap);
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    Object next2 = it3.next();
                    if (linkedHashMap2.get(next2) == null) {
                        linkedHashMap2.put(next2, new ArrayList());
                    }
                    List list = (List) linkedHashMap2.get(next2);
                    if (list != null) {
                        list.add(mutableMap);
                    }
                }
            }
            c1829980xc1.LIZ = linkedHashMap;
            c1829980xc1.LIZIZ = linkedHashMap2;
        }
        for (AbsExposureHelper absExposureHelper : ((LinkedHashMap) viewExposureManager.LIZIZ).values()) {
            absExposureHelper.LIZIZ++;
            absExposureHelper.LJ = absExposureHelper.LIZJ;
            absExposureHelper.LIZJ = System.currentTimeMillis();
            if (absExposureHelper.LJIIIZ.LJIILJJIL.LJI && (!Intrinsics.areEqual(yataStoreData.LIZJ, Strategy.Adjust.INSTANCE))) {
                ((ArrayList) absExposureHelper.LJII).clear();
            }
        }
    }

    public C1829960xbz(RenderTreeManager renderTreeManager, C363430E6o c363430E6o, YataStoreData yataStoreData, C0E6W c0e6w) {
        this.LIZ = renderTreeManager;
        this.LIZIZ = c363430E6o;
        this.LIZJ = yataStoreData;
        this.LIZLLL = c0e6w;
    }
}
