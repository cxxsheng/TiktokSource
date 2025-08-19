package X;

import android.view.View;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.window.base.repository.vo.ProductRatio;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.ec.window.base.setting.ECWindowSettings;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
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
import org.json.JSONObject;

/* renamed from: X.0Nit, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C605920Nit {
    public static final /* synthetic */ int LIZ = 0;

    public static String LJ(WindowLayoutType windowLayoutType) {
        if (windowLayoutType != null && C605930Niu.LIZ[windowLayoutType.ordinal()] == 1) {
            return "single_product";
        }
        return "double_product";
    }

    public static void LJI(PageFinder pageFinder) {
        Intrinsics.checkNotNullParameter(pageFinder, "pageFinder");
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("bst_group_type", "product");
        EcomBcmTracker.setUnitParams(pageFinder, bcmParams);
    }

    public static boolean LIZ(JSONObject jSONObject) {
        boolean z;
        Lazy lazy = ECWindowSettings.LIZ;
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
            CatcherTrace.reportThrowable(th, "c.b.a.e.wi.ba.set.ECWindowSettings", "get47mod13sea1par10", "java/lang/Throwable", ProfileManager.VERSION);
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

    public static Map LIZJ(WindowV2ProductItemVO item) {
        String string;
        String trackTag;
        Object obj;
        Object obj2;
        String type;
        String strLIZ;
        Integer numLIZIZ;
        List<ECRitTag> list;
        ECRitTag eCRitTag;
        Intrinsics.checkNotNullParameter(item, "item");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> map = item.q;
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        linkedHashMap.put("price_type", item.i);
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
        Map<String, ? extends List<ECRitTag>> map2 = item.s;
        if (map2 != null && (list = map2.get("ecom_shop_product_before")) != null && (eCRitTag = (ECRitTag) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            trackTag = eCRitTag.getTrackTag();
        } else {
            trackTag = null;
        }
        String strLIZ2 = "";
        if (trackTag == null) {
            trackTag = "";
        }
        linkedHashMap.put("label_name", trackTag);
        List<ECRitTag> listLIZLLL = item.LIZLLL();
        String str2 = ProfileManager.VERSION;
        if (listLIZLLL == null) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_product_info", obj);
        if (!C337620D5h.LIZJ(item.i)) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_price_info", obj2);
        if (item.LIZIZ() == null) {
            str2 = "0";
        }
        linkedHashMap.put("is_recommend_info", str2);
        C604970NhM c604970NhM = item.v;
        if (c604970NhM != null) {
            strLIZ2 = c604970NhM.LIZ();
        }
        linkedHashMap.put("content_form", strLIZ2);
        if ((!item.B.isEmpty()) && C337620D5h.LIZJ((String) CollectionsKt___CollectionsKt.firstOrNull((List) item.B))) {
            type = ProductRatio.FOURRATIONTHREE.getType();
        } else {
            type = ProductRatio.ONERATIOONE.getType();
        }
        linkedHashMap.put("product_ratio", type);
        linkedHashMap.put("group_id", item.f5334m);
        linkedHashMap.put("rank", String.valueOf(item.y));
        linkedHashMap.put("dynamic_product_status", item.f5333J.getStatus());
        C605200Nhj c605200Nhj = item.I;
        if (c605200Nhj != null) {
            strLIZ = c605200Nhj.LIZ();
        } else {
            strLIZ = null;
        }
        linkedHashMap.put("video_id", strLIZ);
        C605200Nhj c605200Nhj2 = item.I;
        if (c605200Nhj2 != null && (numLIZIZ = c605200Nhj2.LIZIZ()) != null) {
            string2 = numLIZIZ.toString();
        }
        linkedHashMap.put("video_source", string2);
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, org.json.JSONObject] */
    public static JSONObject LIZLLL(WindowV2ProductItemVO item, String str) {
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
                    CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.pro14.pre.ut.ECWindowProductCardEventUtils", "gseapar", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
            }
        }
        return (JSONObject) objectRef.element;
    }

    public static Pair LIZIZ(View view, String btm, boolean z) {
        Intrinsics.checkNotNullParameter(btm, "btm");
        Intrinsics.checkNotNullParameter(view, "view");
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(btm, Boolean.valueOf(z));
        btmItemBuilder.withView(view);
        return TuplesKt.to("btm_id", btmSDK.createBtmId(btmItemBuilder.build()));
    }

    public static void LJFF(PageFinder pageFinder, String str, WindowV2ProductItemVO item) {
        Intrinsics.checkNotNullParameter(pageFinder, "pageFinder");
        Intrinsics.checkNotNullParameter(item, "item");
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("author_id", str);
        bcmParams.put("product_id", item.a);
        bcmParams.put("promotion_id", item.b);
        bcmParams.put("buyin_track", (String) item.C.LIZ(C608240Nmd.LJIL));
        bcmParams.put("c_biz_combo", (String) item.C.LIZ(C608240Nmd.LJIJJLI));
        BcmSDK.setUnitParams(pageFinder, "ecom_sec", bcmParams);
        LJI(pageFinder);
    }
}
