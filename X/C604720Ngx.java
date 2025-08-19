package X;

import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.store.repository.vo.ShopSlcProductItemV2;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ngx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C604720Ngx {
    public static ShopSlcProductItemV2 LIZ(String data, String str) {
        Object objCreateFailure;
        Map<String, String> map;
        Map mapEmptyMap;
        Integer numValueOf;
        Long lValueOf;
        Object objCreateFailure2;
        String strLIZIZ;
        String strLIZJ;
        Object objCreateFailure3;
        long j;
        C0NV8 c0nv8LIZ;
        Intrinsics.checkNotNullParameter(data, "data");
        ShopSlcProductItemV2 shopSlcProductItemV2 = new ShopSlcProductItemV2();
        Object obj = null;
        try {
            Object objFromJson = GsonHelper.get().fromJson(str, Map.class);
            if (!(objFromJson instanceof Map) || (objCreateFailure = (Map) objFromJson) == null) {
                objCreateFailure = MapsKt__MapsKt.emptyMap();
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.rep.vo.ShopSlcProductItemV2$Companion", "transFromRawData", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Map<String, ? extends Object> mapEmptyMap2 = (Map) objCreateFailure;
        if (mapEmptyMap2 == null) {
            mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
        }
        Intrinsics.checkNotNullParameter(mapEmptyMap2, "<set-?>");
        shopSlcProductItemV2.a = mapEmptyMap2;
        Object obj2 = mapEmptyMap2.get("log_extra");
        if (obj2 instanceof Map) {
            map = (Map) obj2;
        } else {
            map = null;
        }
        shopSlcProductItemV2.e = map;
        Object obj3 = shopSlcProductItemV2.a.get("biz_extra");
        if (!(obj3 instanceof Map) || (mapEmptyMap = (Map) obj3) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        String str2 = (String) mapEmptyMap.get("product_id");
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        shopSlcProductItemV2.i = str2;
        shopSlcProductItemV2.j = (String) mapEmptyMap.get("promotion_id");
        String str4 = (String) mapEmptyMap.get("sku_type");
        if (str4 != null) {
            numValueOf = Integer.valueOf(Integer.parseInt(str4));
        } else {
            numValueOf = null;
        }
        shopSlcProductItemV2.k = numValueOf;
        String str5 = (String) mapEmptyMap.get("promotion_source");
        if (str5 != null) {
            lValueOf = Long.valueOf(Long.parseLong(str5));
        } else {
            lValueOf = null;
        }
        shopSlcProductItemV2.l = lValueOf;
        try {
            objCreateFailure2 = (C605580NiL) GsonHelper.get().fromJson((String) mapEmptyMap.get("cart_ctrl_info"), C605580NiL.class);
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.e.sto.rep.vo.ShopSlcProductItemV2$Companion", "transFromRawData", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (Result.m1872isFailureimpl(objCreateFailure2)) {
            objCreateFailure2 = null;
        }
        C605580NiL c605580NiL = (C605580NiL) objCreateFailure2;
        C605550NiI c605550NiI = new C605550NiI();
        boolean z = false;
        if (c605580NiL == null || Intrinsics.areEqual(c605580NiL.LIZIZ(), Boolean.FALSE) || c605580NiL == null || c605580NiL.LIZIZ() == null) {
            z = true;
        }
        c605550NiI.LIZ = Boolean.valueOf(z);
        if (c605580NiL != null && (c0nv8LIZ = c605580NiL.LIZ()) != null) {
            strLIZIZ = c0nv8LIZ.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        c605550NiI.LIZIZ = strLIZIZ;
        if (c605580NiL != null) {
            strLIZJ = c605580NiL.LIZJ();
        } else {
            strLIZJ = null;
        }
        c605550NiI.LIZJ = strLIZJ;
        shopSlcProductItemV2.f5323m = c605550NiI;
        shopSlcProductItemV2.o = (String) mapEmptyMap.get("detail_url");
        shopSlcProductItemV2.p = Intrinsics.areEqual(mapEmptyMap.get("is_not_need_change_detail_url"), ProfileManager.VERSION);
        try {
            Gson gson = GsonHelper.get();
            Object obj4 = mapEmptyMap.get("img_url_list");
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.String");
            objCreateFailure3 = (List) gson.fromJson((String) obj4, new TypeToken<List<? extends String>>() { // from class: X.01ie
            }.getType());
            Result.m1866constructorimpl(objCreateFailure3);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.a.e.sto.rep.vo.ShopSlcProductItemV2$Companion", "transFromRawData", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure3 = ResultKt.createFailure(th3);
            Result.m1866constructorimpl(objCreateFailure3);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure3)) {
            obj = objCreateFailure3;
        }
        shopSlcProductItemV2.n = (List) obj;
        String str6 = (String) mapEmptyMap.get("product_title");
        if (str6 != null) {
            str3 = str6;
        }
        shopSlcProductItemV2.q = str3;
        String str7 = (String) mapEmptyMap.get("timing_sale_start_time");
        if (str7 != null) {
            j = Long.parseLong(str7);
        } else {
            j = 0;
        }
        shopSlcProductItemV2.r = j;
        Intrinsics.areEqual(mapEmptyMap.get("is_appointed"), ProfileManager.VERSION);
        return shopSlcProductItemV2;
    }
}
