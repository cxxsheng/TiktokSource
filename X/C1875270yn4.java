package X;

import com.bytedance.ies.ckresource_combined_impl.gson.GsonUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yn4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1875270yn4 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Map<String, String> LJ;
    public final Map<String, Object> LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C1875270yn4() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1875270yn4)) {
            return false;
        }
        C1875270yn4 c1875270yn4 = (C1875270yn4) obj;
        return Intrinsics.areEqual(this.LIZ, c1875270yn4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1875270yn4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1875270yn4.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1875270yn4.LIZLLL) && Intrinsics.areEqual(this.LJ, c1875270yn4.LJ) && Intrinsics.areEqual(this.LJFF, c1875270yn4.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        String str = this.LIZLLL;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NetRecommendConfig(recommendList=");
        sb.append(this.LIZ);
        sb.append(", cursorList=");
        sb.append(this.LIZIZ);
        sb.append(", countList=");
        sb.append(this.LIZJ);
        sb.append(", imagesUri=");
        sb.append((Object) this.LIZLLL);
        sb.append(", commonMobMap=");
        sb.append(this.LJ);
        sb.append(", commonBodyParams=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static C1875270yn4 LIZ(C1875270yn4 c1875270yn4, String str, Map map, int i) {
        String recommendList;
        String cursorList;
        String countList;
        Map commonBodyParams = map;
        String str2 = str;
        Map<String, String> commonMobMap = null;
        if ((i & 1) != 0) {
            recommendList = c1875270yn4.LIZ;
        } else {
            recommendList = null;
        }
        if ((i & 2) != 0) {
            cursorList = c1875270yn4.LIZIZ;
        } else {
            cursorList = null;
        }
        if ((i & 4) != 0) {
            countList = c1875270yn4.LIZJ;
        } else {
            countList = null;
        }
        if ((i & 8) != 0) {
            str2 = c1875270yn4.LIZLLL;
        }
        if ((i & 16) != 0) {
            commonMobMap = c1875270yn4.LJ;
        }
        if ((i & 32) != 0) {
            commonBodyParams = c1875270yn4.LJFF;
        }
        c1875270yn4.getClass();
        Intrinsics.checkNotNullParameter(recommendList, "recommendList");
        Intrinsics.checkNotNullParameter(cursorList, "cursorList");
        Intrinsics.checkNotNullParameter(countList, "countList");
        Intrinsics.checkNotNullParameter(commonMobMap, "commonMobMap");
        Intrinsics.checkNotNullParameter(commonBodyParams, "commonBodyParams");
        return new C1875270yn4(recommendList, cursorList, countList, str2, commonMobMap, commonBodyParams);
    }

    public /* synthetic */ C1875270yn4(String str, String str2, String str3, Map map, int i) {
        Map mapEmptyMap;
        Map map2 = map;
        String json = str3;
        String json2 = str2;
        String json3 = str;
        if ((i & 1) != 0) {
            json3 = GsonProtectorUtils.toJson(GsonUtils.LIZIZ.getINSTANCE(), CollectionsKt__CollectionsKt.arrayListOf("effect"));
            Intrinsics.checkNotNullExpressionValue(json3, "GsonUtils.INSTANCE.toJson(arrayListOf(\"effect\"))");
        }
        if ((i & 2) != 0) {
            Gson instance = GsonUtils.LIZIZ.getINSTANCE();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("effect", 0);
            json2 = GsonProtectorUtils.toJson(instance, linkedHashMap);
            Intrinsics.checkNotNullExpressionValue(json2, "GsonUtils.INSTANCE.toJso…y { this[\"effect\"] = 0 })");
        }
        if ((i & 4) != 0) {
            Gson instance2 = GsonUtils.LIZIZ.getINSTANCE();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("effect", Integer.valueOf(LivePhotoEditExperiments.DEFAULT));
            json = GsonProtectorUtils.toJson(instance2, linkedHashMap2);
            Intrinsics.checkNotNullExpressionValue(json, "GsonUtils.INSTANCE.toJso…{ this[\"effect\"] = 500 })");
        }
        if ((i & 16) != 0) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        } else {
            mapEmptyMap = null;
        }
        this(json3, json2, json, null, mapEmptyMap, (i & 32) != 0 ? MapsKt__MapsKt.emptyMap() : map2);
    }

    public C1875270yn4(String recommendList, String cursorList, String countList, String str, Map<String, String> commonMobMap, Map<String, ? extends Object> commonBodyParams) {
        Intrinsics.checkNotNullParameter(recommendList, "recommendList");
        Intrinsics.checkNotNullParameter(cursorList, "cursorList");
        Intrinsics.checkNotNullParameter(countList, "countList");
        Intrinsics.checkNotNullParameter(commonMobMap, "commonMobMap");
        Intrinsics.checkNotNullParameter(commonBodyParams, "commonBodyParams");
        this.LIZ = recommendList;
        this.LIZIZ = cursorList;
        this.LIZJ = countList;
        this.LIZLLL = str;
        this.LJ = commonMobMap;
        this.LJFF = commonBodyParams;
    }
}
