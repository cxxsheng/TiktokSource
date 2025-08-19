package Y;

import X.C0D93;
import X.C0DBP;
import X.C0DE8;
import X.C0DGW;
import X.C0DHV;
import X.C0DK2;
import X.C330200CqF;
import X.C339620DCz;
import X.C341070DIo;
import X.C341410DJw;
import X.C342160DMt;
import X.InterfaceC330220CqH;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.api.anchorv3.ECLogExtraData;
import com.bytedance.android.shopping.feed.fullproductinflow.event.InflowFullProductTracker;
import com.bytedance.android.shopping.feed.resourcecard.model.SearchItem;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class ACallableS9S0500000_7 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS9S0500000_7 aCallableS9S0500000_7) {
        String promotionId;
        Integer promotionSource;
        String productId;
        String str;
        PromotionProductBaseStruct baseInfo;
        PromotionProductBaseStruct baseInfo2;
        PromotionProductBaseStruct baseInfo3;
        C342160DMt c342160DMt = new C342160DMt();
        PromotionProductStruct promotionProductStruct = (PromotionProductStruct) aCallableS9S0500000_7.l3;
        String str2 = null;
        if (promotionProductStruct != null && (baseInfo3 = promotionProductStruct.getBaseInfo()) != null) {
            promotionId = baseInfo3.getPromotionId();
        } else {
            promotionId = null;
        }
        c342160DMt.c = promotionId;
        PromotionProductStruct promotionProductStruct2 = (PromotionProductStruct) aCallableS9S0500000_7.l3;
        if (promotionProductStruct2 != null && (baseInfo2 = promotionProductStruct2.getBaseInfo()) != null) {
            promotionSource = baseInfo2.getPromotionSource();
        } else {
            promotionSource = null;
        }
        c342160DMt.e = String.valueOf(promotionSource);
        PromotionProductStruct promotionProductStruct3 = (PromotionProductStruct) aCallableS9S0500000_7.l3;
        if (promotionProductStruct3 != null && (baseInfo = promotionProductStruct3.getBaseInfo()) != null) {
            productId = baseInfo.getProductId();
        } else {
            productId = null;
        }
        c342160DMt.d = productId;
        Boolean bool = (Boolean) aCallableS9S0500000_7.l4;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            str2 = "guess_you_like_product";
        }
        c342160DMt.a = str2;
        if (Intrinsics.areEqual((Boolean) aCallableS9S0500000_7.l4, bool2)) {
            str = "product_card";
        } else {
            str = UGCMonitor.TYPE_VIDEO;
        }
        c342160DMt.b = str;
        Integer num = (Integer) aCallableS9S0500000_7.l0;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c342160DMt, (Context) aCallableS9S0500000_7.l1, (List) aCallableS9S0500000_7.l2);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c342160DMt, (Context) aCallableS9S0500000_7.l1);
            }
        }
        c342160DMt.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c342160DMt.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c342160DMt;
    }

    public static final Object call$1(ACallableS9S0500000_7 aCallableS9S0500000_7) {
        String str;
        C0DHV c0dhvLJIIIIZZ;
        C0DK2 c0dk2LJIILJJIL;
        ArrayList<SearchItem> arrayListLIZJ;
        C341410DJw c341410DJw = new C341410DJw("ecom_inflow_trending_click");
        C0DE8 c0de8 = (C0DE8) aCallableS9S0500000_7.l3;
        if (c0de8 != null) {
            str = c0de8.LJJI;
        } else {
            str = null;
        }
        c341410DJw.a = str;
        JsonObject jsonObject = new JsonObject();
        C0DE8 c0de82 = (C0DE8) aCallableS9S0500000_7.l3;
        if (c0de82 != null && (c0dhvLJIIIIZZ = c0de82.LJIIIIZZ()) != null && (c0dk2LJIILJJIL = c0dhvLJIIIIZZ.LJIILJJIL()) != null && (arrayListLIZJ = c0dk2LJIILJJIL.LIZJ()) != null) {
            Iterator<SearchItem> it = arrayListLIZJ.iterator();
            int i = 0;
            while (it.hasNext()) {
                SearchItem next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String keyword = next.getKeyword();
                if (keyword != null) {
                    jsonObject.addProperty(String.valueOf(i), keyword);
                }
                i = i2;
            }
        }
        c341410DJw.b = jsonObject.toString();
        c341410DJw.c = ((SearchItem) aCallableS9S0500000_7.l4).getKeyword();
        Integer num = (Integer) aCallableS9S0500000_7.l0;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c341410DJw, (Context) aCallableS9S0500000_7.l1, (List) aCallableS9S0500000_7.l2);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c341410DJw, (Context) aCallableS9S0500000_7.l1);
            }
        }
        c341410DJw.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c341410DJw.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c341410DJw;
    }

    public static final Object call$2(ACallableS9S0500000_7 aCallableS9S0500000_7) {
        String enterFrom;
        String strLIZ;
        String videoId;
        String enterFrom2;
        String strOptString;
        String entranceInfo;
        JSONObject jSONObjectOrNull;
        AnchorV3Param anchorV3ParamAl1;
        ECLogExtraData logExtraData;
        AnchorV3Param anchorV3ParamAl12;
        ECLogExtraData logExtraData2;
        AnchorV3Param anchorV3ParamAl13 = ((ProductFeedViewModel) aCallableS9S0500000_7.l2).al1();
        String str = "";
        if (anchorV3ParamAl13 == null || (logExtraData2 = anchorV3ParamAl13.getLogExtraData()) == null || (enterFrom = logExtraData2.getEnterFrom()) == null) {
            enterFrom = "";
        }
        String strLIZJ = ((C0DE8) aCallableS9S0500000_7.l3).LIZJ();
        String strValueOf = String.valueOf(((C0DE8) aCallableS9S0500000_7.l3).LJIL);
        C0DBP c0dbpLIZLLL = ((C0DE8) aCallableS9S0500000_7.l3).LIZLLL();
        if (c0dbpLIZLLL == null || (strLIZ = c0dbpLIZLLL.LIZ()) == null) {
            strLIZ = "";
        }
        C0DE8 c0de8 = (C0DE8) aCallableS9S0500000_7.l3;
        String str2 = c0de8.LJIJJ;
        ProductFeedViewModel productFeedViewModel = c0de8.LJIJ;
        if (productFeedViewModel != null && (anchorV3ParamAl12 = productFeedViewModel.al1()) != null) {
            videoId = anchorV3ParamAl12.getVideoId();
        } else {
            videoId = null;
        }
        ProductFeedViewModel productFeedViewModel2 = ((C0DE8) aCallableS9S0500000_7.l3).LJIJ;
        if (productFeedViewModel2 != null && (anchorV3ParamAl1 = productFeedViewModel2.al1()) != null && (logExtraData = anchorV3ParamAl1.getLogExtraData()) != null) {
            enterFrom2 = logExtraData.getEnterFrom();
        } else {
            enterFrom2 = null;
        }
        if (!Intrinsics.areEqual((Boolean) aCallableS9S0500000_7.l4, Boolean.TRUE)) {
            str = "guess_you_like_product";
        }
        AnchorV3Param anchorV3ParamAl14 = ((ProductFeedViewModel) aCallableS9S0500000_7.l2).al1();
        if (anchorV3ParamAl14 != null && (entranceInfo = anchorV3ParamAl14.getEntranceInfo()) != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(entranceInfo)) != null) {
            strOptString = jSONObjectOrNull.optString("previous_page");
        } else {
            strOptString = null;
        }
        C341070DIo c341070DIo = new C341070DIo(enterFrom, strLIZJ, strValueOf, strLIZ, str2, strOptString, videoId, str, enterFrom2);
        Integer num = (Integer) aCallableS9S0500000_7.l0;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c341070DIo, (Context) aCallableS9S0500000_7.l1, null);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c341070DIo, (Context) aCallableS9S0500000_7.l1);
            }
        }
        c341070DIo.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c341070DIo.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c341070DIo;
    }

    public static final Object call$3(ACallableS9S0500000_7 aCallableS9S0500000_7) {
        String str;
        String productId;
        String eComEntranceForm;
        String enterFrom;
        String enterFrom2;
        C0DGW c0dgw = new C0DGW();
        c0dgw.appendParam("product_tag", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) aCallableS9S0500000_7.l1));
        c0dgw.appendParam("tag_show_scene", UGCMonitor.TYPE_VIDEO);
        if (((C0DE8) aCallableS9S0500000_7.l2).LJIJJLI) {
            str = "video_flow_card";
        } else {
            str = "video_flow_first_card";
        }
        c0dgw.appendParam("tag_show_page_position", str);
        PromotionProductBaseStruct baseInfo = ((PromotionProductStruct) aCallableS9S0500000_7.l3).getBaseInfo();
        if (baseInfo != null) {
            productId = baseInfo.getProductId();
        } else {
            productId = null;
        }
        c0dgw.appendParam("product_id", productId);
        c0dgw.appendParam("ecom_group_type", UGCMonitor.TYPE_VIDEO);
        String str2 = "";
        if (((C0DE8) aCallableS9S0500000_7.l2).LJIJJLI) {
            eComEntranceForm = "guess_you_like";
        } else {
            ECLogExtraData logExtraData = ((AnchorV3Param) aCallableS9S0500000_7.l4).getLogExtraData();
            if (logExtraData == null || (eComEntranceForm = logExtraData.getEComEntranceForm()) == null) {
                eComEntranceForm = "";
            }
        }
        c0dgw.appendParam("ecom_entrance_form", eComEntranceForm);
        c0dgw.appendParam("page_name", "product_flow_page");
        ECLogExtraData logExtraData2 = ((AnchorV3Param) aCallableS9S0500000_7.l4).getLogExtraData();
        if (logExtraData2 == null || (enterFrom = logExtraData2.getEnterFrom()) == null) {
            enterFrom = "";
        }
        c0dgw.appendParam("carrier_source", enterFrom);
        ECLogExtraData logExtraData3 = ((AnchorV3Param) aCallableS9S0500000_7.l4).getLogExtraData();
        if (logExtraData3 == null || (enterFrom2 = logExtraData3.getEnterFrom()) == null) {
            enterFrom2 = "";
        }
        c0dgw.appendParam("source_page", enterFrom2);
        if (((C0DE8) aCallableS9S0500000_7.l2).LJIJJLI) {
            str2 = "guess_you_like_product";
        }
        c0dgw.appendParam("module_label", str2);
        InflowFullProductTracker.LIZ.getClass();
        c0dgw.appendParam(InflowFullProductTracker.LIZLLL());
        c0dgw.appendParam("entrance_info", InflowFullProductTracker.LIZIZ((C339620DCz) aCallableS9S0500000_7.l0, InflowFullProductTracker.LIZLLL()));
        c0dgw.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c0dgw.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        c0dgw.appendParam(InflowFullProductTracker.LIZ(((C339620DCz) aCallableS9S0500000_7.l0).LIZIZ()));
        c0dgw.appendParam(InflowFullProductTracker.LJ());
        return c0dgw;
    }

    public static final Object call$4(ACallableS9S0500000_7 aCallableS9S0500000_7) {
        String str;
        String productId;
        String eComEntranceForm;
        String enterFrom;
        String enterFrom2;
        C0DGW c0dgw = new C0DGW();
        c0dgw.appendParam("product_tag", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) aCallableS9S0500000_7.l1));
        c0dgw.appendParam("tag_show_scene", UGCMonitor.TYPE_VIDEO);
        if (((C0DE8) aCallableS9S0500000_7.l2).LJIJJLI) {
            str = "video_flow_card";
        } else {
            str = "video_flow_first_card";
        }
        c0dgw.appendParam("tag_show_page_position", str);
        PromotionProductBaseStruct baseInfo = ((PromotionProductStruct) aCallableS9S0500000_7.l3).getBaseInfo();
        if (baseInfo != null) {
            productId = baseInfo.getProductId();
        } else {
            productId = null;
        }
        c0dgw.appendParam("product_id", productId);
        c0dgw.appendParam("ecom_group_type", UGCMonitor.TYPE_VIDEO);
        String str2 = "";
        if (((C0DE8) aCallableS9S0500000_7.l2).LJIJJLI) {
            eComEntranceForm = "guess_you_like";
        } else {
            ECLogExtraData logExtraData = ((AnchorV3Param) aCallableS9S0500000_7.l4).getLogExtraData();
            if (logExtraData == null || (eComEntranceForm = logExtraData.getEComEntranceForm()) == null) {
                eComEntranceForm = "";
            }
        }
        c0dgw.appendParam("ecom_entrance_form", eComEntranceForm);
        c0dgw.appendParam("page_name", "product_flow_page");
        ECLogExtraData logExtraData2 = ((AnchorV3Param) aCallableS9S0500000_7.l4).getLogExtraData();
        if (logExtraData2 == null || (enterFrom = logExtraData2.getEnterFrom()) == null) {
            enterFrom = "";
        }
        c0dgw.appendParam("carrier_source", enterFrom);
        ECLogExtraData logExtraData3 = ((AnchorV3Param) aCallableS9S0500000_7.l4).getLogExtraData();
        if (logExtraData3 == null || (enterFrom2 = logExtraData3.getEnterFrom()) == null) {
            enterFrom2 = "";
        }
        c0dgw.appendParam("source_page", enterFrom2);
        if (((C0DE8) aCallableS9S0500000_7.l2).LJIJJLI) {
            str2 = "guess_you_like_product";
        }
        c0dgw.appendParam("module_label", str2);
        InflowFullProductTracker.LIZ.getClass();
        c0dgw.appendParam(InflowFullProductTracker.LIZLLL());
        c0dgw.appendParam("entrance_info", InflowFullProductTracker.LIZIZ((C339620DCz) aCallableS9S0500000_7.l0, InflowFullProductTracker.LIZLLL()));
        c0dgw.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c0dgw.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        c0dgw.appendParam(InflowFullProductTracker.LIZ(((C339620DCz) aCallableS9S0500000_7.l0).LIZIZ()));
        c0dgw.appendParam(InflowFullProductTracker.LJ());
        return c0dgw;
    }

    public ACallableS9S0500000_7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
        this.l4 = obj5;
    }
}
