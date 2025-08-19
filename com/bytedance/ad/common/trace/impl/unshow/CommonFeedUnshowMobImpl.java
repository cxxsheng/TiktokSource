package com.bytedance.ad.common.trace.impl.unshow;

import X.InterfaceC938200aPf;
import X.InterfaceC938280aPn;
import X.InterfaceC939210aRI;
import android.util.LruCache;
import com.bytedance.ad.common.trace.impl.common.CommonTraceImpl;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS125S0101000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class CommonFeedUnshowMobImpl<T extends InterfaceC938280aPn> implements InterfaceC938200aPf<T> {
    public final Lazy LIZ;
    public final Lazy LIZIZ;
    public final String LIZJ;
    public final InterfaceC939210aRI LIZLLL;
    public final boolean LJ;
    public final Function1<JSONObject, Unit> LJFF;
    public final long LJI;

    public final CommonTraceImpl LJFF() {
        return (CommonTraceImpl) this.LIZ.getValue();
    }

    @Override // X.InterfaceC938200aPf
    public final Map<String, JSONObject> LIZIZ() {
        Map<String, JSONObject> mapSnapshot = ((LruCache) this.LIZIZ.getValue()).snapshot();
        Intrinsics.checkNotNullExpressionValue(mapSnapshot, "showInfos.snapshot()");
        return mapSnapshot;
    }

    @Override // X.InterfaceC938200aPf
    public final void LIZLLL(Function1<? super JSONObject, Unit> function1) {
        LJFF().LIZLLL(new ALambdaS888S0100000_4((Function1) function1, 5));
    }

    @Override // X.InterfaceC938200aPf
    public final void LIZ(String key) throws JSONException {
        JSONObject jSONObjectLIZJ;
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.LJI != -1 && (jSONObjectLIZJ = LJFF().LIZJ(key)) != null) {
            if (System.currentTimeMillis() - jSONObjectLIZJ.optLong("show_time") >= this.LJI) {
                LJFF().LJFF(key, null);
            } else {
                jSONObjectLIZJ.put("type", 3);
            }
        }
    }

    @Override // X.InterfaceC938200aPf
    public final void onFeedFetchData(List<? extends T> list) throws JSONException {
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
        for (T t2 : list) {
            String key = t2.getKey();
            JSONObject initData = t2.getInitData();
            initData.put("type", 1);
            initData.put("inner_key", t2.getKey());
            Pair pair = new Pair(key, initData);
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        LJFF().LJI(linkedHashMap, true);
    }

    @Override // X.InterfaceC938200aPf
    public final void LJ(String key, Function1<? super JSONObject, Unit> function1) {
        Intrinsics.checkNotNullParameter(key, "key");
        LJFF().LJIIIZ(key, AFLambdaS353S0000000_1.get$arr$(2));
        JSONObject jSONObjectLIZJ = LJFF().LIZJ(key);
        if (jSONObjectLIZJ != null) {
            ((LruCache) this.LIZIZ.getValue()).put(key, jSONObjectLIZJ);
        }
        if (this.LJI == -1) {
            LJFF().LJFF(key, function1);
            return;
        }
        JSONObject jSONObjectLIZJ2 = LJFF().LIZJ(key);
        if (jSONObjectLIZJ2 == null || function1 == null) {
            return;
        }
        function1.invoke(jSONObjectLIZJ2);
    }

    @Override // X.InterfaceC938200aPf
    public final void LIZJ(int i, String key, Function1 function1) {
        Intrinsics.checkNotNullParameter(key, "key");
        LJFF().LJIIIZ(key, new ALambdaS125S0101000_22(i, function1, 0));
    }

    public CommonFeedUnshowMobImpl(InterfaceC939210aRI depend, boolean z, Function1 function1, long j) {
        Intrinsics.checkNotNullParameter(depend, "depend");
        this.LIZJ = "unshow";
        this.LIZLLL = depend;
        this.LJ = z;
        this.LJFF = function1;
        this.LJI = j;
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 5));
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(1));
    }
}
