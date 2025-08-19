package com.bytedance.android.ec.window.base.dynamicview.common;

import X.AbstractC616920O1n;
import X.C0O03;
import X.C0O0M;
import X.C0O0S;
import X.C0O0T;
import X.C0O0Y;
import X.C0O0Z;
import X.C0O1M;
import X.C614570Nwq;
import Y.AConsumerS101S0100000_14;
import Y.AOSubscribeS363S0200000_14;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.window.base.db.WindowDatabase;
import com.bytedance.android.ec.window.base.dynamicview.virtualview.UIViewGroup;
import com.bytedance.android.window.shop.home.ECWindowActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS65S1000000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class WindowDynamicViewCache implements LifecycleEventObserver {
    public static final WindowDynamicViewCache a = new WindowDynamicViewCache();
    public static final boolean b = ECAppInfoService.INSTANCE.isDebugOrLocalTest();
    public static final ConcurrentHashMap<String, C0O0T> c = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, AbstractC616920O1n<? extends View, ?>> d = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, AbstractC616920O1n<? extends View, ?>> e = new ConcurrentHashMap<>();
    public static final JsonObject f = new JsonObject();
    public static final ConcurrentHashMap<AbstractC616920O1n<? extends View, ?>, List<View>> g = new ConcurrentHashMap<>();

    public static UIViewGroup LIZIZ(String str) {
        UIViewGroup uIViewGroupLIZ = null;
        if (str == null) {
            return null;
        }
        C0O0Y c0o0y = (C0O0Y) C0O0Z.LIZIZ(C0O0Y.class, str);
        if (c0o0y != null) {
            List siblings = CollectionsKt__CollectionsKt.emptyList();
            Intrinsics.checkNotNullParameter(siblings, "siblings");
            uIViewGroupLIZ = C0O1M.LIZ(null, c0o0y, siblings);
            if (uIViewGroupLIZ != null) {
                e.put(str, uIViewGroupLIZ);
            }
        }
        return uIViewGroupLIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.AbstractC616920O1n LIZJ(java.lang.String r5) {
        /*
            r4 = 0
            if (r5 != 0) goto L4
            return r4
        L4:
            boolean r0 = com.bytedance.android.ec.window.base.dynamicview.common.WindowDynamicViewCache.b
            if (r0 == 0) goto L55
            com.bytedance.android.ec.sdk.helper.ECAppInfoService r0 = com.bytedance.android.ec.sdk.helper.ECAppInfoService.INSTANCE
            android.content.Context r0 = r0.getApplicationContext()
            if (r0 == 0) goto L53
            java.io.File r3 = new java.io.File
            java.io.File r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r5)
            java.lang.String r0 = ".json"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.<init>(r2, r0)
            boolean r0 = r3.exists()
            if (r0 == 0) goto L53
            r0 = 1
            java.lang.String r0 = kotlin.io.FilesKt.readText$default(r3, r4, r0, r4)
        L34:
            com.bytedance.android.ec.window.base.dynamicview.virtualview.UIViewGroup r2 = LIZIZ(r0)
            if (r2 == 0) goto L55
            boolean r0 = X.C0O03.LIZ
            if (r0 != 0) goto L52
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getUIViewElementByName: read "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = " from local file"
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
        L52:
            return r2
        L53:
            r0 = r4
            goto L34
        L55:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0O1n<? extends android.view.View, ?>> r3 = com.bytedance.android.ec.window.base.dynamicview.common.WindowDynamicViewCache.d
            java.lang.Object r2 = r3.get(r5)
            X.0O1n r2 = (X.AbstractC616920O1n) r2
            if (r2 == 0) goto L7b
            boolean r0 = X.C0O03.LIZ
            if (r0 != 0) goto L7a
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getUIViewElementByName: hit cache "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = " for templateName = "
            r1.append(r0)
            r1.append(r5)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
        L7a:
            return r2
        L7b:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0O0T> r0 = com.bytedance.android.ec.window.base.dynamicview.common.WindowDynamicViewCache.c
            java.lang.Object r0 = r0.get(r5)
            X.0O0T r0 = (X.C0O0T) r0
            if (r0 != 0) goto L86
            return r4
        L86:
            java.lang.String r1 = r0.LIZ()
            java.lang.Class<X.0O0Y> r0 = X.C0O0Y.class
            java.lang.Object r2 = X.C0O0Z.LIZIZ(r0, r1)
            X.0O0Y r2 = (X.C0O0Y) r2
            if (r2 == 0) goto La6
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            java.lang.String r0 = "siblings"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            com.bytedance.android.ec.window.base.dynamicview.virtualview.UIViewGroup r4 = X.C0O1M.LIZ(r4, r2, r1)
            if (r4 == 0) goto La6
            r3.put(r5, r4)
        La6:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.window.base.dynamicview.common.WindowDynamicViewCache.LIZJ(java.lang.String):X.0O1n");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.HashMap, java.util.LinkedHashMap] */
    public final void LJ(List<C0O0T> list) {
        ?? EmptyMap;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((C0O0T) obj).LIZJ() != null && (!StringsKt__StringsKt.isBlank(r0))) {
                    arrayList.add(obj);
                }
            }
            EmptyMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10)), 16));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                String strLIZJ = ((C0O0T) next).LIZJ();
                if (strLIZJ == null) {
                    strLIZJ = "";
                }
                EmptyMap.put(strLIZJ, next);
            }
        } else {
            EmptyMap = MapsKt__MapsKt.emptyMap();
        }
        if (EmptyMap.isEmpty()) {
            return;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry<String, C0O0T> entry : c.entrySet()) {
            String key = entry.getKey();
            C0O0T value = entry.getValue();
            C0O0T c0o0t = (C0O0T) EmptyMap.get(key);
            if (c0o0t != null && !Intrinsics.areEqual(value.LIZIZ(), c0o0t.LIZIZ())) {
                linkedHashSet.add(key);
            }
        }
        ConcurrentHashMap concurrentHashMap = c;
        concurrentHashMap.putAll(EmptyMap);
        synchronized (this) {
            for (Map.Entry entry2 : concurrentHashMap.entrySet()) {
                String str = (String) entry2.getKey();
                String strLIZIZ = ((C0O0T) entry2.getValue()).LIZIZ();
                if (strLIZIZ != null) {
                    f.addProperty(str, strLIZIZ);
                }
            }
        }
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
            d.remove(next2);
        }
    }

    public static View LIZ(Context context, String str) {
        View viewRemove;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        AbstractC616920O1n abstractC616920O1nLIZJ = LIZJ(str);
        if (abstractC616920O1nLIZJ == null) {
            return null;
        }
        ConcurrentHashMap<AbstractC616920O1n<? extends View, ?>, List<View>> concurrentHashMap = g;
        List<View> list = concurrentHashMap.get(abstractC616920O1nLIZJ);
        if (list != null && (!list.isEmpty())) {
            viewRemove = list.remove(0);
        } else {
            viewRemove = null;
        }
        if (!C0O03.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getUIViewByName cache size = ");
            List<View> list2 = concurrentHashMap.get(abstractC616920O1nLIZJ);
            if (list2 != null) {
                numValueOf = Integer.valueOf(list2.size());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(", uiViewElement = ");
            sb.append(abstractC616920O1nLIZJ);
            StringBuilderCache.release(sb);
        }
        if (viewRemove != null) {
            return viewRemove;
        }
        AbstractC616920O1n abstractC616920O1nLIZJ2 = LIZJ(str);
        if (abstractC616920O1nLIZJ2 == null) {
            return null;
        }
        return abstractC616920O1nLIZJ2.LIZLLL(context, true);
    }

    public static void LIZLLL(ECWindowActivity context, Map cacheConfig) {
        Observable observableCreate;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cacheConfig, "cacheConfig");
        for (Map.Entry entry : cacheConfig.entrySet()) {
            final String layoutName = (String) entry.getKey();
            int iIntValue = ((Number) entry.getValue()).intValue();
            if (d.containsKey(layoutName)) {
                AbstractC616920O1n<? extends View, ?> abstractC616920O1nLIZJ = LIZJ(layoutName);
                C0O0M.LIZ(abstractC616920O1nLIZJ, "uiViewElement");
                if (abstractC616920O1nLIZJ != null) {
                    ConcurrentHashMap<AbstractC616920O1n<? extends View, ?>, List<View>> concurrentHashMap = g;
                    List<View> arrayList = concurrentHashMap.get(abstractC616920O1nLIZJ);
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                        concurrentHashMap.put(abstractC616920O1nLIZJ, arrayList);
                    }
                    for (int i = 0; i < iIntValue; i++) {
                        arrayList.add(abstractC616920O1nLIZJ.LIZLLL(context, true));
                    }
                    if (!C0O03.LIZ) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("cache made for ");
                        sb.append(layoutName);
                        sb.append(", cnt = ");
                        sb.append(iIntValue);
                        sb.append(", uiViewElement = ");
                        sb.append(abstractC616920O1nLIZJ);
                        StringBuilderCache.release(sb);
                    }
                }
            } else {
                Intrinsics.checkNotNullParameter(layoutName, "layoutName");
                final WindowDatabase windowDatabaseLIZ = C614570Nwq.LIZ.LIZ();
                if (windowDatabaseLIZ == null) {
                    observableCreate = Observable.just(CollectionsKt__CollectionsKt.emptyList());
                    Intrinsics.checkNotNullExpressionValue(observableCreate, "just(...)");
                } else {
                    observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0O0R
                        @Override // io.reactivex.ObservableOnSubscribe
                        public final void subscribe(ObservableEmitter<List<C0O0S>> it) {
                            List<C0O0S> listLIZ;
                            Intrinsics.checkNotNullParameter(it, "it");
                            C0O0V c0o0v = C0O0V.LIZ;
                            WindowDatabase windowDatabase = windowDatabaseLIZ;
                            String str = layoutName;
                            synchronized (c0o0v) {
                                listLIZ = windowDatabase.LIZLLL().LIZ(str);
                            }
                            it.onNext(listLIZ);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                }
                observableCreate.subscribeOn(Schedulers.io()).observeOn(Schedulers.computation()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS65S1000000_14(layoutName, 1), 11), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(21), 11));
            }
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        String strLIZ;
        Observable observableCreate;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_DESTROY) {
            g.clear();
            for (Map.Entry<String, C0O0T> entry : c.entrySet()) {
                String key = entry.getKey();
                C0O0T value = entry.getValue();
                String strLIZIZ = value.LIZIZ();
                if (strLIZIZ != null && (strLIZ = value.LIZ()) != null) {
                    C0O0S c0o0s = new C0O0S(key, strLIZIZ, strLIZ);
                    WindowDatabase windowDatabaseLIZ = C614570Nwq.LIZ.LIZ();
                    if (windowDatabaseLIZ == null) {
                        observableCreate = Observable.just(-1L);
                        Intrinsics.checkNotNullExpressionValue(observableCreate, "just(...)");
                    } else {
                        observableCreate = Observable.create(new AOSubscribeS363S0200000_14(windowDatabaseLIZ, c0o0s, 2));
                        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                    }
                    observableCreate.subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(c0o0s, 38), 11), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(20), 11));
                }
            }
            source.getLifecycle().removeObserver(this);
        }
    }
}
