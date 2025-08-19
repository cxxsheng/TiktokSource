package X;

import com.bytedance.android.blender.base.core.ability.BlenderFetchScene;
import com.bytedance.android.blender.base.core.basic.ApiConfigOption;
import com.bytedance.android.blender.base.core.util.BlenderFetchUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1EGF, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EGF {

    @SerializedName("api_config")
    public final JSONObject LIZ;

    @SerializedName("page_dsl")
    public final JSONObject LIZIZ;
    public final C1EGP LIZJ;
    public final List<String> LIZLLL;
    public final List<String> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1EGF)) {
            return false;
        }
        C1EGF c1egf = (C1EGF) obj;
        return Intrinsics.areEqual(this.LIZ, c1egf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1egf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1egf.LIZJ);
    }

    public final int hashCode() {
        JSONObject jSONObject = this.LIZ;
        int iHashCode = (jSONObject == null ? 0 : jSONObject.hashCode()) * 31;
        JSONObject jSONObject2 = this.LIZIZ;
        return ((iHashCode + (jSONObject2 != null ? jSONObject2.hashCode() : 0)) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InitialConfig(apiConfig=");
        sb.append(this.LIZ);
        sb.append(", pageDsl=");
        sb.append(this.LIZIZ);
        sb.append(", blenderContext=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JSONObject LIZIZ() {
        return this.LIZ;
    }

    public final Map<String, C1EGM> LIZ(JSONObject globalInfo) {
        JSONObject jSONObjectOptJSONObject;
        Map mapLIZIZ;
        InterfaceC2181341AIn interfaceC2181341AInLIZIZ;
        InterfaceC2181341AIn interfaceC2181341AInLIZIZ2;
        Intrinsics.checkNotNullParameter(globalInfo, "globalInfo");
        JSONObject jSONObject = this.LIZ;
        if (jSONObject == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("prefetch_apis");
        String strOptString = this.LIZ.optString("version");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<String> list = this.LIZLLL;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String str = (String) obj;
            C1EGS c1egsLJI = this.LIZJ.LJI();
            if (c1egsLJI != null && (interfaceC2181341AInLIZIZ2 = c1egsLJI.LIZIZ()) != null && interfaceC2181341AInLIZIZ2.LIZ(str)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject(str2)) != null) {
                C1EGS c1egsLJI2 = this.LIZJ.LJI();
                if (c1egsLJI2 != null && (interfaceC2181341AInLIZIZ = c1egsLJI2.LIZIZ()) != null) {
                    mapLIZIZ = interfaceC2181341AInLIZIZ.LIZIZ(BlenderFetchScene.PREFETCH, str2);
                } else {
                    mapLIZIZ = null;
                }
                JSONObject jSONObjectLJIJ = C337620D5h.LJIJ(mapLIZIZ);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put(ApiConfigOption.CONFIG_TIME_OUT.getValue(), Long.valueOf(jSONObjectOptJSONObject.optInt(r7.getValue())));
                String strOptString2 = jSONObjectOptJSONObject.optString("url");
                String str3 = "";
                if (strOptString2 == null) {
                    strOptString2 = "";
                }
                String strOptString3 = jSONObjectOptJSONObject.optString("method");
                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                String upperCase = strOptString3.toUpperCase();
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                if (strOptString != null) {
                    str3 = strOptString;
                }
                Regex regex = BlenderFetchUtil.LIZ;
                linkedHashMap.put(str2, new C1EGM(str2, strOptString2, upperCase, (Map<String, String>) BlenderFetchUtil.LIZJ(jSONObjectOptJSONObject.optJSONObject("data"), jSONObjectLJIJ, globalInfo).getFirst(), (Map<String, String>) BlenderFetchUtil.LIZJ(jSONObjectOptJSONObject.optJSONObject("headers"), jSONObjectLJIJ, globalInfo).getFirst(), (Map<String, String>) BlenderFetchUtil.LIZJ(jSONObjectOptJSONObject.optJSONObject("params"), jSONObjectLJIJ, globalInfo).getFirst(), linkedHashMap2, str3));
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
    public C1EGF(JSONObject jSONObject, JSONObject jSONObject2, C1EGP blenderContext) {
        ?? EmptyList;
        ?? EmptyList2;
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray jSONArrayOptJSONArray2;
        Intrinsics.checkNotNullParameter(blenderContext, "blenderContext");
        this.LIZ = jSONObject;
        this.LIZIZ = jSONObject2;
        this.LIZJ = blenderContext;
        if (jSONObject != null && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("rules")) != null && (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("prefetch_apis")) != null) {
            EmptyList = new ArrayList();
            int length = jSONArrayOptJSONArray2.length();
            for (int i = 0; i < length; i++) {
                EmptyList.add(jSONArrayOptJSONArray2.get(i).toString());
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        this.LIZLLL = EmptyList;
        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("rules")) != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("update_global_props_sequence")) != null) {
            EmptyList2 = new ArrayList();
            int length2 = jSONArrayOptJSONArray.length();
            for (int i2 = 0; i2 < length2; i2++) {
                EmptyList2.add(jSONArrayOptJSONArray.get(i2).toString());
            }
        } else {
            EmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        this.LJ = EmptyList2;
    }
}
