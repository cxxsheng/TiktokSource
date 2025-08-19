package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NkZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C606960NkZ {

    @SerializedName("item_type")
    public final Integer LIZ;

    @SerializedName("dynamic_insert_card_info")
    public final JsonObject LIZIZ;

    @SerializedName("unique_id")
    public final String LIZJ;

    @SerializedName("ui_log_extra")
    public final Map<String, Map<String, String>> LIZLLL;

    @SerializedName("item_index")
    public final Integer LJ;

    @SerializedName(alternate = {"product", "recommend_mall", "recommend_store", UGCMonitor.TYPE_VIDEO, "live_product", "hot_title", "appointment", "mix_livehot_product", "sync_products", "lynx_common_card", "livehot_latest_info", "livehot_recommend_title", "live_product_list", "coupon_collect", "video_product_card", "author", "follow_buy", "fans_comments", "bubbles", "anchor_bottom_item", "hint_bar", "vertical_margin"}, value = "")
    public final JsonElement LJFF;

    @SerializedName("lynx_extension_card")
    public final JsonElement LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C606960NkZ)) {
            return false;
        }
        C606960NkZ c606960NkZ = (C606960NkZ) obj;
        return Intrinsics.areEqual(this.LIZ, c606960NkZ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c606960NkZ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c606960NkZ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c606960NkZ.LIZLLL) && Intrinsics.areEqual(this.LJ, c606960NkZ.LJ) && Intrinsics.areEqual(this.LJFF, c606960NkZ.LJFF) && Intrinsics.areEqual(this.LJI, c606960NkZ.LJI);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        JsonObject jsonObject = this.LIZIZ;
        int iHashCode2 = (iHashCode + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, Map<String, String>> map = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        Integer num2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        JsonElement jsonElement = this.LJFF;
        int iHashCode6 = (iHashCode5 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
        JsonElement jsonElement2 = this.LJI;
        return iHashCode6 + (jsonElement2 != null ? jsonElement2.hashCode() : 0);
    }

    public final Integer LIZ() {
        return this.LJ;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public final Map<String, Map<String, String>> LJFF() {
        return this.LIZLLL;
    }

    public final String LJI() {
        return this.LIZJ;
    }

    public C606960NkZ() {
        this(null, null, null, null, null, null, null);
    }

    public final C0NJX LIZLLL() {
        JsonElement jsonElement = this.LJI;
        if (jsonElement == null) {
            return null;
        }
        return (C0NJX) C616402Lv.LIZ(jsonElement, C0NJX.class);
    }

    public final boolean LJII() {
        if (this.LIZ != null && this.LJFF != null) {
            return false;
        }
        return true;
    }

    public final Map<String, String> LJ() {
        JsonObject jsonObject = this.LIZIZ;
        if (jsonObject == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        if (jsonObject.keySet().isEmpty()) {
            return MapsKt__MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set<String> setKeySet = this.LIZIZ.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
        for (String str : setKeySet) {
            JsonElement jsonElement = this.LIZIZ.get(str);
            if (jsonElement.isJsonPrimitive()) {
                linkedHashMap.put(str, jsonElement.getAsJsonPrimitive().getAsString());
            } else if (jsonElement.isJsonObject()) {
                linkedHashMap.put(str, jsonElement.getAsJsonObject().toString());
            } else {
                linkedHashMap.put(str, jsonElement.toString());
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0091 A[PHI: r0
      0x0091: PHI (r0v16 java.lang.Object) = (r0v9 java.lang.Object), (r0v18 java.lang.Object) binds: [B:46:0x00c2, B:33:0x008f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            r5 = this;
            r0 = 0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            r3 = 1
            java.lang.String r2 = "ec_gson_adapter_opt"
            if (r0 == 0) goto L79
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L47
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L47
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L47
        L26:
            java.lang.Object r4 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
        L2a:
            java.lang.Number r4 = (java.lang.Number) r4
            int r0 = r4.intValue()
            if (r0 != r3) goto Lc6
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "MixFullItem@"
            r1.append(r0)
            int r0 = super.hashCode()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r0
        L47:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L65
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L5f
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L60
        L5f:
            r0 = r4
        L60:
            java.lang.Object r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
            goto L26
        L65:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L77
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L26
        L77:
            r0 = r4
            goto L26
        L79:
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L93
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L93
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L93
        L91:
            r4 = r0
            goto L2a
        L93:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto Lb2
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto Lab
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto Lac
        Lab:
            r0 = r4
        Lac:
            java.lang.Object r4 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
            goto L2a
        Lb2:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L91
            goto L2a
        Lc6:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "MixFullItem(itemType="
            r1.append(r0)
            java.lang.Integer r0 = r5.LIZ
            r1.append(r0)
            java.lang.String r0 = ", data="
            r1.append(r0)
            com.google.gson.JsonElement r0 = r5.LJFF
            r1.append(r0)
            r0 = 41
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C606960NkZ.toString():java.lang.String");
    }

    public final <T> T LIZIZ(Class<T> cls) {
        JsonElement jsonElement;
        if (cls == null || (jsonElement = this.LJFF) == null) {
            return null;
        }
        return (T) C616402Lv.LIZ(jsonElement, cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C606960NkZ(Integer num, JsonObject jsonObject, String str, Map<String, ? extends Map<String, String>> map, Integer num2, JsonElement jsonElement, JsonElement jsonElement2) {
        this.LIZ = num;
        this.LIZIZ = jsonObject;
        this.LIZJ = str;
        this.LIZLLL = map;
        this.LJ = num2;
        this.LJFF = jsonElement;
        this.LJI = jsonElement2;
    }
}
