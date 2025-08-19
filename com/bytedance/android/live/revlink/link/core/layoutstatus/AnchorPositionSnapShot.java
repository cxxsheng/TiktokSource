package com.bytedance.android.live.revlink.link.core.layoutstatus;

import X.AbstractC20975316vs;
import X.C0AKV;
import X.C1639270seQ;
import X.C17AR;
import X.C20974716vm;
import X.C20978116wK;
import X.InterfaceC20978916wS;
import X.InterfaceC20979516wY;
import Y.AComparatorS819S0100000_43;
import Y.AObjectS465S0200000_43;
import com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2;
import com.bytedance.android.livesdk.link.model.api.IPkLinkUserInfo;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLayoutDetailBridge;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class AnchorPositionSnapShot implements InterfaceC20978916wS<Map<String, ? extends Integer>> {
    public final AnchorLinkUserCenterV2 a;
    public final InterfaceC20979516wY b;
    public final C20974716vm c;
    public final CompositeDisposable d;
    public Map<String, Integer> e;
    public Map<String, Integer> f;

    @Override // X.InterfaceC20978916wS
    public final void detach() {
        this.d.clear();
        this.e = MapsKt__MapsKt.emptyMap();
    }

    @Override // X.InterfaceC20978916wS
    public final void LIZIZ() {
        DisposableKt.bind(this.a.LJ(new AnchorPositionSnapShot$attach$1(this)), this.d);
        DisposableKt.bind(C17AR.LIZLLL(this.c.LIZIZ(), new AnchorPositionSnapShot$attach$2(this)), this.d);
    }

    public final boolean LIZJ(List list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AbstractC20975316vs uiLayout = this.b.getUiLayout();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C1639270seQ.LIZ(((IPkLinkUserInfo) it.next()).getUser()));
        }
        int i = 0;
        for (Object obj : CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS819S0100000_43(new AObjectS465S0200000_43(uiLayout, this, 5), 4))) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Integer numValueOf = Integer.valueOf(i);
            if (obj == null) {
                obj = "";
            }
            linkedHashMap.put(obj, numValueOf);
            i = i2;
        }
        if (LIZ(linkedHashMap, this.e)) {
            return false;
        }
        this.e = linkedHashMap;
        return true;
    }

    public final boolean LIZLLL(C0AKV c0akv) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : MapsKt__MapsKt.toMap(c0akv.LIZ).entrySet()) {
            linkedHashMap.put(entry.getKey(), Integer.valueOf(((int) ((IAnchorLayoutDetailBridge) entry.getValue()).getPosition()) - 1));
        }
        if (LIZ(linkedHashMap, this.f)) {
            return false;
        }
        this.f = linkedHashMap;
        return true;
    }

    public final boolean LIZ(Map<String, Integer> map, Map<String, Integer> map2) {
        Integer num;
        if (map == null && map2 == null) {
            return true;
        }
        if (map == null || map2 == null || map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            String key = entry.getKey();
            int iIntValue = entry.getValue().intValue();
            if (map2.containsKey(key)) {
                num = map2.get(key);
            } else {
                num = null;
            }
            Integer num2 = num;
            if (num2 == null || num2.intValue() != iIntValue) {
                return false;
            }
        }
        return true;
    }

    public AnchorPositionSnapShot(AnchorLinkUserCenterV2 anchorLinkUserCenterV2, C20978116wK snapShotContext, C20974716vm context) {
        Intrinsics.checkNotNullParameter(anchorLinkUserCenterV2, "anchorLinkUserCenterV2");
        Intrinsics.checkNotNullParameter(snapShotContext, "snapShotContext");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = anchorLinkUserCenterV2;
        this.b = snapShotContext;
        this.c = context;
        this.d = new CompositeDisposable();
        this.e = MapsKt__MapsKt.emptyMap();
        this.f = MapsKt__MapsKt.emptyMap();
    }
}
