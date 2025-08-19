package com.bytedance.android.latch.prefetch.internal;

import X.C618202Mn;
import java.util.Map;
import java.util.SortedMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class PrefetchRequest {
    public final String LIZ;
    public final String LIZIZ;
    public final SortedMap<String, String> LIZJ;
    public final SortedMap<String, Object> LIZLLL;
    public final JSONObject LJ;
    public final Map<String, String> LJFF;
    public final String LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;

    public final int hashCode() {
        return ((Number) this.LJIIIZ.getValue()).intValue();
    }

    public final String toString() {
        return (String) this.LJII.getValue();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof PrefetchRequest)) {
            return false;
        }
        PrefetchRequest prefetchRequest = (PrefetchRequest) obj;
        if (!Intrinsics.areEqual(this.LIZ, prefetchRequest.LIZ) || !Intrinsics.areEqual(this.LIZIZ, prefetchRequest.LIZIZ) || !Intrinsics.areEqual(this.LIZJ, prefetchRequest.LIZJ) || !Intrinsics.areEqual(this.LIZLLL, prefetchRequest.LIZLLL) || !Intrinsics.areEqual(this.LJ, prefetchRequest.LJ) || !Intrinsics.areEqual(this.LJFF, prefetchRequest.LJFF)) {
            return false;
        }
        return true;
    }

    public PrefetchRequest(String url, String method, SortedMap<String, String> sortedMap, SortedMap<String, Object> sortedMap2, JSONObject jSONObject, Map<String, String> map, String callbackId) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(callbackId, "callbackId");
        this.LIZ = url;
        this.LIZIZ = method;
        this.LIZJ = sortedMap;
        this.LIZLLL = sortedMap2;
        this.LJ = jSONObject;
        this.LJFF = map;
        this.LJI = callbackId;
        this.LJII = LazyKt__LazyJVMKt.lazy(new Function0<String>() { // from class: com.bytedance.android.latch.prefetch.internal.PrefetchRequest$str$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() throws JSONException {
                Object objLIZIZ;
                StringBuilder sb = new StringBuilder();
                PrefetchRequest prefetchRequest = this.this$0;
                sb.append(C618202Mn.LIZ(prefetchRequest.LIZ, prefetchRequest.LIZLLL));
                sb.append(',');
                JSONObject jSONObject2 = this.this$0.LJ;
                if (jSONObject2 != null) {
                    objLIZIZ = C618202Mn.LIZIZ(jSONObject2);
                } else {
                    objLIZIZ = "{}";
                }
                sb.append(objLIZIZ);
                return sb.toString();
            }
        });
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new Function0<JSONObject>() { // from class: com.bytedance.android.latch.prefetch.internal.PrefetchRequest$jsonObject$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ JSONObject invoke() throws JSONException {
                JSONObject jSONObjectLJ;
                JSONObject jSONObjectLJ2;
                JSONObject jSONObjectPut = new JSONObject().put("url", this.this$0.LIZ).put("method", this.this$0.LIZIZ);
                SortedMap<String, String> sortedMap3 = this.this$0.LIZJ;
                JSONObject jSONObjectLJ3 = null;
                if (sortedMap3 != null) {
                    jSONObjectLJ = C618202Mn.LJ(sortedMap3);
                } else {
                    jSONObjectLJ = null;
                }
                JSONObject jSONObjectPut2 = jSONObjectPut.put("headers", jSONObjectLJ);
                SortedMap<String, Object> sortedMap4 = this.this$0.LIZLLL;
                if (sortedMap4 != null) {
                    jSONObjectLJ2 = C618202Mn.LJ(sortedMap4);
                } else {
                    jSONObjectLJ2 = null;
                }
                JSONObject jSONObjectPut3 = jSONObjectPut2.put("params", jSONObjectLJ2).put("data", this.this$0.LJ);
                Map<String, String> map2 = this.this$0.LJFF;
                if (map2 != null) {
                    jSONObjectLJ3 = C618202Mn.LJ(map2);
                }
                return jSONObjectPut3.put("extras", jSONObjectLJ3);
            }
        });
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new Function0<Integer>() { // from class: com.bytedance.android.latch.prefetch.internal.PrefetchRequest.hashCode.2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int iHashCode;
                int iHashCode2;
                int iHashCode3;
                int iHashCode4 = ((PrefetchRequest.this.LIZ.hashCode() * 31) + PrefetchRequest.this.LIZIZ.hashCode()) * 31;
                SortedMap<String, String> sortedMap3 = PrefetchRequest.this.LIZJ;
                int iHashCode5 = 0;
                if (sortedMap3 != null) {
                    iHashCode = sortedMap3.hashCode();
                } else {
                    iHashCode = 0;
                }
                int i = (iHashCode4 + iHashCode) * 31;
                SortedMap<String, Object> sortedMap4 = PrefetchRequest.this.LIZLLL;
                if (sortedMap4 != null) {
                    iHashCode2 = sortedMap4.hashCode();
                } else {
                    iHashCode2 = 0;
                }
                int i2 = (i + iHashCode2) * 31;
                JSONObject jSONObject2 = PrefetchRequest.this.LJ;
                if (jSONObject2 != null) {
                    iHashCode3 = jSONObject2.hashCode();
                } else {
                    iHashCode3 = 0;
                }
                int i3 = (i2 + iHashCode3) * 31;
                Map<String, String> map2 = PrefetchRequest.this.LJFF;
                if (map2 != null) {
                    iHashCode5 = map2.hashCode();
                }
                return Integer.valueOf(i3 + iHashCode5);
            }
        });
    }
}
