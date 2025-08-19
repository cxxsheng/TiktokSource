package X;

import android.view.View;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.store.repository.vo.ShopSlcProductItemV2;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.ec.store.setting.ECStoreSettings;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0NhB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C604860NhB {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZJ(ShopSlcProductItemV2 item) {
        Intrinsics.checkNotNullParameter(item, "item");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> map = item.e;
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        return linkedHashMap;
    }

    public static boolean LIZ(JSONObject jSONObject) {
        boolean z;
        Lazy lazy = ECStoreSettings.LIZ;
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_store_disable_modify_search_param", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_store_disable_modify_search_param", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_store_disable_modify_search_param", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.set.ecs1", "get47mod13sea1par10", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (((Boolean) shopSetting).booleanValue()) {
            return true;
        }
        String strOptString = jSONObject.optString("previous_page");
        boolean zAreEqual = Intrinsics.areEqual(strOptString, "order_list_search");
        boolean zAreEqual2 = Intrinsics.areEqual(jSONObject.optString("search_jump"), ProfileManager.VERSION);
        if (!Intrinsics.areEqual(strOptString, "search_order_center_tab_shop") && !Intrinsics.areEqual(strOptString, "ecom_search_except_search_order_center_shop")) {
            z = false;
        } else {
            z = true;
        }
        if ((zAreEqual && zAreEqual2) || z) {
            return true;
        }
        return false;
    }

    public static Map LIZLLL(StoreV2ProductItemVO item) {
        String string;
        String trackTag;
        Object obj;
        Object obj2;
        String strLJ;
        Integer numLJFF;
        String strLIZLLL;
        List<ECRitTag> list;
        ECRitTag eCRitTag;
        Intrinsics.checkNotNullParameter(item, "item");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> map = item.o;
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        linkedHashMap.put("price_type", item.h);
        linkedHashMap.put("product_id", item.a);
        String str = item.b;
        String string2 = null;
        if (str == null || str.length() <= 0) {
            str = item.a;
        }
        linkedHashMap.put("commodity_id", str);
        Long l = item.c;
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        linkedHashMap.put("commodity_type", string);
        Map<String, ? extends List<ECRitTag>> map2 = item.q;
        if (map2 != null && (list = map2.get("ecom_shop_product_before")) != null && (eCRitTag = (ECRitTag) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            trackTag = eCRitTag.getTrackTag();
        } else {
            trackTag = null;
        }
        String str2 = "";
        if (trackTag == null) {
            trackTag = "";
        }
        linkedHashMap.put("label_name", trackTag);
        List<ECRitTag> listLIZJ = item.LIZJ();
        String str3 = ProfileManager.VERSION;
        if (listLIZJ == null) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_product_info", obj);
        if (!C337620D5h.LIZJ(item.h)) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_price_info", obj2);
        if (item.LIZIZ() == null) {
            str3 = "0";
        }
        linkedHashMap.put("is_recommend_info", str3);
        C604960NhL c604960NhL = item.f5328t;
        if (c604960NhL == null) {
            strLJ = "";
        } else {
            strLJ = c604960NhL.LJ();
        }
        linkedHashMap.put("content_form", strLJ);
        linkedHashMap.put("product_ratio", item.LIZ());
        String str4 = item.l;
        if (str4 == null) {
            str4 = "";
        }
        linkedHashMap.put("group_id", str4);
        linkedHashMap.put("rank", String.valueOf(item.w));
        linkedHashMap.put("dynamic_product_status", item.I.getStatus());
        C605190Nhi c605190Nhi = item.H;
        if (c605190Nhi != null && (strLIZLLL = c605190Nhi.LIZLLL()) != null) {
            str2 = strLIZLLL;
        }
        linkedHashMap.put("video_id", str2);
        C605190Nhi c605190Nhi2 = item.H;
        if (c605190Nhi2 != null && (numLJFF = c605190Nhi2.LJFF()) != null) {
            string2 = numLJFF.toString();
        }
        linkedHashMap.put("video_source", string2);
        return linkedHashMap;
    }

    public static Pair LIZIZ(View view, String btm) {
        Intrinsics.checkNotNullParameter(btm, "btm");
        Intrinsics.checkNotNullParameter(view, "view");
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(btm, Boolean.FALSE);
        btmItemBuilder.withView(view);
        return TuplesKt.to("btm_id", btmSDK.createBtmId(btmItemBuilder.build()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, org.json.JSONObject] */
    public static JSONObject LJ(String str, StoreV2ProductItemVO item) throws JSONException {
        boolean z;
        Intrinsics.checkNotNullParameter(item, "item");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (str != null) {
            if (str.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                try {
                    ?? jSONObject = new JSONObject(str);
                    if (!LIZ(jSONObject)) {
                        jSONObject.put("list_item_id", item.a);
                    }
                    objectRef.element = jSONObject;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.sto.pro14.pre.ut.ecp19", "gseapar", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
            }
        }
        return (JSONObject) objectRef.element;
    }
}
