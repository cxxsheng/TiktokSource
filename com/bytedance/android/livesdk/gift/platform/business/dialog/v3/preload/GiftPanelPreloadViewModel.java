package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload;

import X.C1486800ogV;
import X.C1650070svq;
import X.C1650200sw3;
import X.C1650210sw4;
import X.C1650480swV;
import X.C21201417rF;
import X.InterfaceC1651700syT;
import android.view.View;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.livesdk.gift.platform.core.giftlist.RevenueImageUrlService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.properties.ReadOnlyProperty;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class GiftPanelPreloadViewModel extends ViewModel {
    public final ConcurrentHashMap<GiftPanelPreloadView, ArrayList<View>> a = new ConcurrentHashMap<>();
    public final Map<Integer, GiftPanelPreloadView> b;
    public final Lazy c;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.a.clear();
        ((RevenueImageUrlService) C1486800ogV.LIZ(RevenueImageUrlService.class)).a.clear();
    }

    public final boolean Yk1() {
        if (this.a.size() == this.b.size()) {
            ConcurrentHashMap<GiftPanelPreloadView, ArrayList<View>> concurrentHashMap = this.a;
            ArrayList arrayList = new ArrayList(concurrentHashMap.size());
            Iterator<Map.Entry<GiftPanelPreloadView, ArrayList<View>>> it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(it.next().getValue().size()));
            }
            if (CollectionsKt___CollectionsKt.sumOfInt(arrayList) == ((Number) this.c.getValue()).intValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public GiftPanelPreloadViewModel() {
        GiftPanelPreloadView.Companion.getClass();
        List<GiftPanelPreloadView> value = GiftPanelPreloadView.allViews$delegate.getValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10)), 16));
        for (Object obj : value) {
            linkedHashMap.put(Integer.valueOf(((GiftPanelPreloadView) obj).getLayoutId()), obj);
        }
        this.b = linkedHashMap;
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(131));
        C1650210sw4.LIZ.getClass();
        C1650210sw4.LIZLLL = (C1650070svq) GiftPreloadSettingsKt.LIZIZ.getValue(null, GiftPreloadSettingsKt.LIZ[0]);
        C1650200sw3 c1650200sw3 = C1650200sw3.LIZ;
        c1650200sw3.getClass();
        C1650200sw3.LJ = (C1650480swV) C1650200sw3.LIZJ.getValue(c1650200sw3, C1650200sw3.LIZIZ[0]);
        C21201417rF c21201417rF = C21201417rF.LIZ;
        c21201417rF.getClass();
        ReadOnlyProperty readOnlyProperty = C21201417rF.LIZLLL;
        KProperty<?>[] kPropertyArr = C21201417rF.LIZIZ;
        C21201417rF.LJJIFFI = ((Boolean) readOnlyProperty.getValue(c21201417rF, kPropertyArr[1])).booleanValue();
        C21201417rF.LJJIII = (InterfaceC1651700syT) C21201417rF.LJIIIZ.getValue(c21201417rF, kPropertyArr[7]);
    }
}
