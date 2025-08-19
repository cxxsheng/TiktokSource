package com.bytedance.android.annie.lynx.service.latch;

import X.AbstractC646102Xg;
import X.AnonymousClass0259;
import X.C02LE;
import X.C02LI;
import X.C02LJ;
import X.C02LO;
import X.C02LU;
import X.C1484260ocP;
import X.C645802Xd;
import X.C646702Xm;
import X.InterfaceC712802jb;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.lynx.service.latch.LatchPrefetchProcessorHolder;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.latch.prefetch.internal.ProcessManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class LatchPrefetchProcessorHolder {
    public static final Map<String, C02LU> LIZ = new LinkedHashMap();

    public static void LIZ(final List list) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init channels: ");
        sb.append(list);
        C1484260ocP.LIZLLL("LatchPrefetchProcessorHolder", StringBuilderCache.release(sb), false);
        final C645802Xd c645802Xd = new C645802Xd(new Function0<List<? extends String>>() { // from class: com.bytedance.android.annie.lynx.service.latch.LatchPrefetchProcessorHolder$initActual$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<? extends String> invoke() {
                return list;
            }
        });
        Observable observableFilter = Observable.fromIterable(((InterfaceC712802jb) Annie.LJIIIZ(InterfaceC712802jb.class, "host")).LJIIL()).flatMap(new Function() { // from class: X.02Xe
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                final InterfaceC705002iL loader = (InterfaceC705002iL) obj;
                Intrinsics.checkNotNullParameter(loader, "loader");
                Observable observableFromIterable = Observable.fromIterable(c645802Xd.LIZ.invoke());
                final C645802Xd c645802Xd2 = c645802Xd;
                return observableFromIterable.map(new Function(c645802Xd2, loader) { // from class: X.02Xf
                    public final /* synthetic */ InterfaceC705002iL a;

                    {
                        this.a = loader;
                    }

                    @Override // io.reactivex.functions.Function
                    public final Object apply(Object obj2) {
                        String node = (String) obj2;
                        Intrinsics.checkNotNullParameter(node, "node");
                        InterfaceC705002iL loader2 = this.a;
                        Intrinsics.checkNotNullExpressionValue(loader2, "loader");
                        return new C646302Xi(loader2, node);
                    }
                });
            }
        }).subscribeOn(Schedulers.io()).map(new Function() { // from class: X.02iK
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                C646302Xi channelLoader = (C646302Xi) obj;
                Intrinsics.checkNotNullParameter(channelLoader, "channelLoader");
                InterfaceC705002iL interfaceC705002iL = channelLoader.LIZ;
                String str = channelLoader.LIZIZ;
                c645802Xd.getClass();
                InputStream inputStreamLIZ = interfaceC705002iL.LIZ("latch.json", str);
                if (inputStreamLIZ != null) {
                    Reader inputStreamReader = new InputStreamReader(inputStreamLIZ, Charsets.UTF_8);
                    if (!(inputStreamReader instanceof BufferedReader)) {
                        inputStreamReader = new BufferedReader(inputStreamReader, 8192);
                    }
                    Throwable th = null;
                    try {
                        String text = TextStreamsKt.readText(inputStreamReader);
                        CloseableKt.closeFinally(inputStreamReader, null);
                        if (text != null) {
                            return new C646702Xm(str, text);
                        }
                    } finally {
                    }
                }
                return C646702Xm.LIZJ;
            }
        }).onErrorReturn(new Function() { // from class: X.02Xb
            @Override // io.reactivex.functions.Function
            public final Object apply(Object it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return C646702Xm.LIZJ;
            }
        }).filter(new Predicate() { // from class: X.02Xc
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (it != C646702Xm.LIZJ) {
                    return true;
                }
                return false;
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableFilter, "get() {\n            val …onfig.INVALID }\n        }");
        observableFilter.subscribeOn(Schedulers.io()).filter(new Predicate() { // from class: X.02Xa
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                Intrinsics.checkNotNullParameter((C646702Xm) obj, "<name for destructuring parameter 0>");
                return !StringsKt__StringsKt.isBlank(r2.LIZIZ);
            }
        }).toList().observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.02XY
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                String str;
                List<C646702Xm> it = (List) obj;
                Intrinsics.checkNotNullExpressionValue(it, "it");
                if (!it.isEmpty()) {
                    StringBuilder sb2 = new StringBuilder("init processor: ");
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(it, 10));
                    Iterator<T> it2 = it.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(((C646702Xm) it2.next()).LIZ);
                    }
                    sb2.append(arrayList);
                    C1484260ocP.LIZLLL("LatchPrefetchProcessorHolder", sb2.toString(), false);
                    JSONObject jSONObject = new JSONObject();
                    AtomicInteger atomicInteger = new AtomicInteger();
                    Map<String, C02LU> map = LatchPrefetchProcessorHolder.LIZ;
                    LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(it, 10)), 16));
                    for (C646702Xm c646702Xm : it) {
                        String str2 = c646702Xm.LIZ;
                        if (str2 == null) {
                            str = "";
                        } else {
                            str = str2;
                        }
                        Pair pair = new Pair(str2, LatchPrefetchProcessorHolder.LIZIZ(jSONObject, atomicInteger, it, str, CollectionsKt__CollectionsJVMKt.listOf(c646702Xm.LIZIZ)));
                        linkedHashMap.put(pair.getFirst(), pair.getSecond());
                    }
                    map.putAll(MapsKt__MapsKt.plus(linkedHashMap, new Pair(null, LatchPrefetchProcessorHolder.LIZIZ(jSONObject, atomicInteger, it, null, CollectionsKt__CollectionsKt.emptyList()))));
                }
            }
        }, new Consumer() { // from class: X.02XZ
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                C1484260ocP.LIZJ("LatchPrefetchProcessorHolder", (Throwable) obj, false);
            }
        });
    }

    public static final C02LU LIZIZ(final JSONObject jSONObject, final AtomicInteger atomicInteger, final List<C646702Xm> list, final String str, final List<String> list2) {
        AbstractC646102Xg<C02LU> abstractC646102Xg = new AbstractC646102Xg<C02LU>() { // from class: X.02Xh
        };
        AnnieX.LJII();
        abstractC646102Xg.LIZLLL = false;
        AnonymousClass0259 workerExecutor = new Executor() { // from class: X.0259
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                Schedulers.io().scheduleDirect(runnable);
            }
        };
        Intrinsics.checkNotNullParameter(workerExecutor, "workerExecutor");
        abstractC646102Xg.LIZIZ = workerExecutor;
        abstractC646102Xg.LIZJ = new C02LE() { // from class: X.02Xj
            @Override // X.C02LE
            public final List<String> getConfigString() {
                return list2;
            }
        };
        C02LI c02li = new C02LI() { // from class: X.02Xk
            @Override // X.C02LI
            public final void LIZ(long j, boolean z) throws JSONException {
                String str2 = str;
                if (str2 != null) {
                    if (z) {
                        jSONObject.put(str2, j);
                    } else {
                        jSONObject.put(str2, -1);
                    }
                    if (atomicInteger.incrementAndGet() == list.size()) {
                        ((InterfaceC1482660oZp) Annie.LJIIIZ(InterfaceC1482660oZp.class, "host")).LJZ().LIZIZ(null, "latch_load_config", null, null, jSONObject, null, null, 1, null);
                    }
                }
            }
        };
        C02LE c02le = abstractC646102Xg.LIZJ;
        if (c02le != null) {
            Executor executor = abstractC646102Xg.LIZIZ;
            if (executor != null) {
                C02LJ c02lj = new C02LJ(executor, c02le, c02li);
                C02LO c02lo = new C02LO(new ProcessManager(executor), c02lj);
                String business = abstractC646102Xg.LIZ;
                Intrinsics.checkNotNullParameter(business, "business");
                C02LU c02lu = new C02LU(business, c02lo, c02lj);
                if (Intrinsics.areEqual(business, "default_business")) {
                    C02LU.LIZIZ = c02lu;
                }
                if (abstractC646102Xg.LIZLLL) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(abstractC646102Xg.LIZ);
                    sb.append('@');
                    sb.append(c02lu.hashCode());
                    String businessTag = StringBuilderCache.release(sb);
                    Intrinsics.checkNotNullParameter(businessTag, "businessTag");
                }
                return c02lu;
            }
            "workerExecutor must be provided.".toString();
            throw new IllegalStateException("workerExecutor must be provided.");
        }
        "configProvider must be provided.".toString();
        throw new IllegalStateException("configProvider must be provided.");
    }
}
