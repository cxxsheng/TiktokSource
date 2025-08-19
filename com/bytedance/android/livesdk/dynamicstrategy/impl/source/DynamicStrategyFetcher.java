package com.bytedance.android.livesdk.dynamicstrategy.impl.source;

import X.C1430760nE7;
import X.C1619280s8B;
import X.C1619750s8w;
import X.C1619770s8y;
import X.C1619790s90;
import X.C1620030s9O;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C2488909iO;
import X.C945080aal;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS18S1001000_32;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class DynamicStrategyFetcher {
    public static final DynamicStrategyFetcher INSTANCE = new DynamicStrategyFetcher();
    public static Disposable fetchDisposable;

    public final void updateStrategyWhenLaunch(Function0<Unit> function0) {
        C1619280s8B c1619280s8B = C1619280s8B.LIZ;
        if (!c1619280s8B.getValue().LIZIZ()) {
            return;
        }
        fetchStrategy(1, c1619280s8B.getValue().LIZJ(), function0);
    }

    public final void updateStrategyWhenMessageNotify(Function0<Unit> function0) {
        if (!C1619280s8B.LIZ.getValue().LIZIZ()) {
            return;
        }
        fetchStrategy(2, false, function0);
    }

    public final void updateStrategyWhenUserChanged(Function0<Unit> function0, boolean z) {
        if (!C1619280s8B.LIZ.getValue().LIZIZ()) {
            return;
        }
        fetchStrategy(4, z, function0);
    }

    private final boolean safeRemoveIf(Collection<C1619770s8y> collection, Function1<? super C1619770s8y, Boolean> function1) {
        Iterator<C1619770s8y> it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (function1.invoke(it.next()).booleanValue()) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    private final boolean checkEqualStrategy(List<? extends C1619770s8y> list, List<? extends C1619770s8y> list2) {
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (true) {
            String str = "";
            if (!it.hasNext()) {
                break;
            }
            String str2 = ((C1619770s8y) it.next()).LIZIZ;
            if (str2 != null) {
                str = str2;
            }
            arrayList.add(str);
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            String str3 = ((C1619770s8y) it2.next()).LIZIZ;
            if (str3 == null) {
                str3 = "";
            }
            arrayList2.add(str3);
        }
        List list3 = CollectionsKt___CollectionsKt.toList(arrayList2);
        if (mutableList.size() != list3.size()) {
            return false;
        }
        mutableList.removeAll(list3);
        if (mutableList.size() != 0) {
            return false;
        }
        return true;
    }

    private final List<C1619770s8y> mergeStrategy(List<? extends C1619770s8y> list, C1619790s90 c1619790s90) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        List<C1619770s8y> list2 = c1619790s90.LIZ;
        if (list2 != null) {
            for (C1619770s8y c1619770s8y : list2) {
                INSTANCE.safeRemoveIf(arrayList, new ALambdaS903S0100000_19(c1619770s8y, 44));
                Intrinsics.checkNotNull(c1619770s8y);
                arrayList.add(c1619770s8y);
            }
        }
        List<C1619770s8y> list3 = c1619790s90.LIZIZ;
        if (list3 != null) {
            Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                INSTANCE.safeRemoveIf(arrayList, new ALambdaS903S0100000_19((C1619770s8y) it.next(), 45));
            }
        }
        return arrayList;
    }

    private final void fetchStrategy(int i, boolean z, Function0<Unit> function0) {
        String strLJII;
        Disposable disposable = fetchDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        String str = "";
        if (z) {
            strLJII = "";
        } else {
            strLJII = SharedPrefHelper.LIZJ(C1621630sBy.LJI(), "live_dynamic_strategy_info").LJII("strategy_version", "");
            Intrinsics.checkNotNullExpressionValue(strLJII, "getString(...)");
        }
        DynamicStrategyApi dynamicStrategyApi = (DynamicStrategyApi) LiveClient.get().getService(DynamicStrategyApi.class);
        if (dynamicStrategyApi == null) {
            return;
        }
        String str2 = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.android.livesdk.dynamicstrategy.impl.source.DynamicStrategyFetcher$fetchStrategy$requestTag$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }).second;
        if (str2 != null) {
            str = str2;
        }
        C1620030s9O.LJI("DynamicStrategy_fetch", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("action", "start"), TuplesKt.to("request_scene", Integer.valueOf(i)), TuplesKt.to("version", strLJII)));
        Observable<C1430760nE7<C1619750s8w, C2488909iO>> observableFetchStrategy = dynamicStrategyApi.fetchStrategy(i, strLJII, str);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        fetchDisposable = observableFetchStrategy.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS18S1001000_32(i, strLJII, 0), 175), new AConsumerS119S0100000_32((Function1) new ALambdaS18S1001000_32(i, strLJII, 1), 175));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateStrategy(int r9, X.C1619750s8w r10, java.lang.String r11) throws org.json.JSONException {
        /*
            r8 = this;
            int r1 = r10.LIZ
            r3 = 1
            if (r1 == r3) goto Le5
            r0 = 2
            java.lang.String r2 = "incrementStrategies"
            if (r1 == r0) goto Lb2
            r0 = 3
            if (r1 != r0) goto Led
            java.util.List r1 = X.C782780UgT.LIZ()
            X.0s90 r0 = r10.LIZJ
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            java.util.List r1 = r8.mergeStrategy(r1, r0)
            java.util.List<X.0s8y> r5 = r10.LIZIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            boolean r0 = r8.checkEqualStrategy(r1, r5)
            if (r0 != 0) goto Lae
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r1.iterator()
        L2e:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L42
            java.lang.Object r0 = r1.next()
            X.0s8y r0 = (X.C1619770s8y) r0
            java.lang.String r0 = r0.LIZIZ
            if (r0 == 0) goto L2e
            r2.add(r0)
            goto L2e
        L42:
            java.util.List r7 = kotlin.collections.CollectionsKt.toList(r2)
            java.util.List<X.0s8y> r0 = r10.LIZIZ
            if (r0 == 0) goto L6d
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r0.iterator()
        L53:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L67
            java.lang.Object r0 = r1.next()
            X.0s8y r0 = (X.C1619770s8y) r0
            java.lang.String r0 = r0.LIZIZ
            if (r0 == 0) goto L53
            r2.add(r0)
            goto L53
        L67:
            java.util.List r6 = kotlin.collections.CollectionsKt.toList(r2)
            if (r6 != 0) goto L71
        L6d:
            java.util.List r6 = kotlin.collections.CollectionsKt.emptyList()
        L71:
            java.lang.String r4 = "version"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r4)
            java.lang.String r0 = "merge"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "full"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            java.lang.String r2 = "requestScene"
            r3.put(r2, r9)
            com.bytedance.android.livesdk.dynamicstrategy.api.utils.DynamicStrategyMonitor$Event r0 = com.bytedance.android.livesdk.dynamicstrategy.api.utils.DynamicStrategyMonitor.Event.StrategyCheckError
            X.0aaB r1 = com.bytedance.android.livesdk.dynamicstrategy.api.utils.DynamicStrategyMonitor.LIZ(r0)
            r1.LIZIZ(r3)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r9)
            r1.LJIIIIZZ(r0, r2)
            r1.LJIIIIZZ(r11, r4)
            java.lang.String r0 = "mergeList"
            r1.LJIIIIZZ(r7, r0)
            java.lang.String r0 = "fullList"
            r1.LJIIIIZZ(r6, r0)
            com.bytedance.android.live.core.monitor.LiveMonitor r0 = r1.LIZ()
            r0.LIZ()
        Lae:
            X.C782780UgT.LIZIZ(r11, r5)
            return
        Lb2:
            X.0s90 r1 = r10.LIZJ
            java.util.List<X.0s8y> r0 = r1.LIZ
            if (r0 == 0) goto Lbe
            int r0 = r0.size()
            if (r0 != 0) goto Le3
        Lbe:
            java.util.List<X.0s8y> r0 = r1.LIZIZ
            if (r0 == 0) goto Lc8
            int r0 = r0.size()
            if (r0 != 0) goto Le3
        Lc8:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto Led
            java.util.List r1 = X.C782780UgT.LIZ()
            X.0s90 r0 = r10.LIZJ
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            java.util.List r0 = r8.mergeStrategy(r1, r0)
            X.C782780UgT.LIZIZ(r11, r0)
            return
        Le3:
            r3 = 0
            goto Lc8
        Le5:
            java.util.List<X.0s8y> r0 = r10.LIZIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            X.C782780UgT.LIZIZ(r11, r0)
        Led:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.dynamicstrategy.impl.source.DynamicStrategyFetcher.updateStrategy(int, X.0s8w, java.lang.String):void");
    }
}
