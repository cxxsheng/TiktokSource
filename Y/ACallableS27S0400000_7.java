package Y;

import X.C0D93;
import X.C0DE8;
import X.C0DGW;
import X.C0DHV;
import X.C0DK2;
import X.C330200CqF;
import X.C337210D3s;
import X.C341300DJl;
import X.C341410DJw;
import X.C342180DMv;
import X.InterfaceC330220CqH;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.entranceinfo.EntranceInfoScene;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParam;
import com.bytedance.android.shopping.anchorv3.repository.dto.InnerFlowPageStyleDTO;
import com.bytedance.android.shopping.anchorv3.repository.dto.PageStyle;
import com.bytedance.android.shopping.api.anchorv3.ECLogExtraData;
import com.bytedance.android.shopping.feed.resourcecard.model.SearchItem;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class ACallableS27S0400000_7 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS27S0400000_7 aCallableS27S0400000_7) {
        try {
            C337210D3s.LIZ((JSONObject) aCallableS27S0400000_7.l0, (EntranceInfoScene) aCallableS27S0400000_7.l1, (Set) aCallableS27S0400000_7.l2, (Set) aCallableS27S0400000_7.l3);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.com.im.ent7.che1.EntranceInfoCheckUtils$passCheck$1$3", "cal", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS27S0400000_7 aCallableS27S0400000_7) {
        try {
            C337210D3s.LIZ((JSONObject) aCallableS27S0400000_7.l0, (EntranceInfoScene) aCallableS27S0400000_7.l1, (Set) aCallableS27S0400000_7.l2, (Set) aCallableS27S0400000_7.l3);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.com.im.ent7.che1.EntranceInfoCheckUtils$passCheckAndReturnJSONObject$1$3", "cal", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS27S0400000_7 aCallableS27S0400000_7) {
        String productId;
        String promotionId;
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        PromotionProductBaseStruct baseInfo;
        Promotion promotionLJFF2;
        PromotionProductStruct promotionInfo2;
        PromotionProductBaseStruct baseInfo2;
        Promotion promotionLJFF3;
        PromotionProductStruct promotionInfo3;
        PromotionProductBaseStruct baseInfo3;
        C342180DMv c342180DMv = new C342180DMv("inflow_sku_component_click");
        c342180DMv.a = "product_flow_page";
        C0DE8 c0de8 = (C0DE8) aCallableS27S0400000_7.l3;
        Integer promotionSource = null;
        if (c0de8 != null && (promotionLJFF3 = c0de8.LJFF()) != null && (promotionInfo3 = promotionLJFF3.getPromotionInfo()) != null && (baseInfo3 = promotionInfo3.getBaseInfo()) != null) {
            productId = baseInfo3.getProductId();
        } else {
            productId = null;
        }
        c342180DMv.b = productId;
        C0DE8 c0de82 = (C0DE8) aCallableS27S0400000_7.l3;
        if (c0de82 != null && (promotionLJFF2 = c0de82.LJFF()) != null && (promotionInfo2 = promotionLJFF2.getPromotionInfo()) != null && (baseInfo2 = promotionInfo2.getBaseInfo()) != null) {
            promotionId = baseInfo2.getPromotionId();
        } else {
            promotionId = null;
        }
        c342180DMv.c = promotionId;
        C0DE8 c0de83 = (C0DE8) aCallableS27S0400000_7.l3;
        if (c0de83 != null && (promotionLJFF = c0de83.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null) {
            promotionSource = baseInfo.getPromotionSource();
        }
        c342180DMv.d = String.valueOf(promotionSource);
        Integer num = (Integer) aCallableS27S0400000_7.l0;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c342180DMv, (Context) aCallableS27S0400000_7.l1, (List) aCallableS27S0400000_7.l2);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c342180DMv, (Context) aCallableS27S0400000_7.l1);
            }
        }
        c342180DMv.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c342180DMv.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c342180DMv;
    }

    public static final Object call$4(ACallableS27S0400000_7 aCallableS27S0400000_7) {
        String str;
        String productId;
        String eComEntranceForm;
        ECLogExtraData logExtraData;
        String enterFrom;
        String enterFrom2;
        ECLogExtraData logExtraData2;
        ECLogExtraData logExtraData3;
        PromotionProductStruct promotionInfo;
        PromotionProductBaseStruct baseInfo;
        C0DGW c0dgw = new C0DGW();
        c0dgw.appendParam("product_tag", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) aCallableS27S0400000_7.l1));
        c0dgw.appendParam("tag_show_scene", UGCMonitor.TYPE_VIDEO);
        if (((C0DE8) aCallableS27S0400000_7.l2).LJIJJLI) {
            str = "video_flow_card";
        } else {
            str = "video_flow_first_card";
        }
        c0dgw.appendParam("tag_show_page_position", str);
        Promotion promotionLJFF = ((C0DE8) aCallableS27S0400000_7.l2).LJFF();
        if (promotionLJFF != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null) {
            productId = baseInfo.getProductId();
        } else {
            productId = null;
        }
        c0dgw.appendParam("product_id", productId);
        c0dgw.appendParam("ecom_group_type", UGCMonitor.TYPE_VIDEO);
        String str2 = "";
        if (((C0DE8) aCallableS27S0400000_7.l2).LJIJJLI) {
            eComEntranceForm = "guess_you_like";
        } else {
            AnchorV3Param anchorV3Param = (AnchorV3Param) aCallableS27S0400000_7.l3;
            if (anchorV3Param == null || (logExtraData = anchorV3Param.getLogExtraData()) == null || (eComEntranceForm = logExtraData.getEComEntranceForm()) == null) {
                eComEntranceForm = "";
            }
        }
        c0dgw.appendParam("ecom_entrance_form", eComEntranceForm);
        c0dgw.appendParam("page_name", "product_flow_page");
        AnchorV3Param anchorV3Param2 = (AnchorV3Param) aCallableS27S0400000_7.l3;
        if (anchorV3Param2 == null || (logExtraData3 = anchorV3Param2.getLogExtraData()) == null || (enterFrom = logExtraData3.getEnterFrom()) == null) {
            enterFrom = "";
        }
        c0dgw.appendParam("carrier_source", enterFrom);
        AnchorV3Param anchorV3Param3 = (AnchorV3Param) aCallableS27S0400000_7.l3;
        if (anchorV3Param3 == null || (logExtraData2 = anchorV3Param3.getLogExtraData()) == null || (enterFrom2 = logExtraData2.getEnterFrom()) == null) {
            enterFrom2 = "";
        }
        c0dgw.appendParam("source_page", enterFrom2);
        if (((C0DE8) aCallableS27S0400000_7.l2).LJIJJLI) {
            str2 = "guess_you_like_product";
        }
        c0dgw.appendParam("module_label", str2);
        Integer num = (Integer) aCallableS27S0400000_7.l0;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c0dgw, null, null);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c0dgw, null);
            }
        }
        c0dgw.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c0dgw.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c0dgw;
    }

    public static final Object call$5(ACallableS27S0400000_7 aCallableS27S0400000_7) {
        String str;
        C0DHV c0dhvLJIIIIZZ;
        C0DK2 c0dk2LJIILJJIL;
        ArrayList<SearchItem> arrayListLIZJ;
        C341410DJw c341410DJw = new C341410DJw("ecom_inflow_trending_show");
        C0DE8 c0de8 = (C0DE8) aCallableS27S0400000_7.l3;
        if (c0de8 != null) {
            str = c0de8.LJJI;
        } else {
            str = null;
        }
        c341410DJw.a = str;
        JsonObject jsonObject = new JsonObject();
        C0DE8 c0de82 = (C0DE8) aCallableS27S0400000_7.l3;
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
        Integer num = (Integer) aCallableS27S0400000_7.l0;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c341410DJw, (Context) aCallableS27S0400000_7.l1, (List) aCallableS27S0400000_7.l2);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c341410DJw, (Context) aCallableS27S0400000_7.l1);
            }
        }
        c341410DJw.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c341410DJw.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c341410DJw;
    }

    public static final Object call$6(ACallableS27S0400000_7 aCallableS27S0400000_7) {
        String productId;
        String promotionId;
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        PromotionProductBaseStruct baseInfo;
        Promotion promotionLJFF2;
        PromotionProductStruct promotionInfo2;
        PromotionProductBaseStruct baseInfo2;
        Promotion promotionLJFF3;
        PromotionProductStruct promotionInfo3;
        PromotionProductBaseStruct baseInfo3;
        C342180DMv c342180DMv = new C342180DMv("inflow_sku_component_show");
        c342180DMv.a = "product_flow_page";
        C0DE8 c0de8 = (C0DE8) aCallableS27S0400000_7.l3;
        Integer promotionSource = null;
        if (c0de8 != null && (promotionLJFF3 = c0de8.LJFF()) != null && (promotionInfo3 = promotionLJFF3.getPromotionInfo()) != null && (baseInfo3 = promotionInfo3.getBaseInfo()) != null) {
            productId = baseInfo3.getProductId();
        } else {
            productId = null;
        }
        c342180DMv.b = productId;
        C0DE8 c0de82 = (C0DE8) aCallableS27S0400000_7.l3;
        if (c0de82 != null && (promotionLJFF2 = c0de82.LJFF()) != null && (promotionInfo2 = promotionLJFF2.getPromotionInfo()) != null && (baseInfo2 = promotionInfo2.getBaseInfo()) != null) {
            promotionId = baseInfo2.getPromotionId();
        } else {
            promotionId = null;
        }
        c342180DMv.c = promotionId;
        C0DE8 c0de83 = (C0DE8) aCallableS27S0400000_7.l3;
        if (c0de83 != null && (promotionLJFF = c0de83.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null) {
            promotionSource = baseInfo.getPromotionSource();
        }
        c342180DMv.d = String.valueOf(promotionSource);
        Integer num = (Integer) aCallableS27S0400000_7.l0;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c342180DMv, (Context) aCallableS27S0400000_7.l1, (List) aCallableS27S0400000_7.l2);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c342180DMv, (Context) aCallableS27S0400000_7.l1);
            }
        }
        c342180DMv.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c342180DMv.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c342180DMv;
    }

    public static final Object call$2(ACallableS27S0400000_7 aCallableS27S0400000_7) {
        Integer numValueOf;
        String str;
        String str2;
        String sourcePage;
        String str3;
        String str4;
        Long productId;
        ProductFeedViewModel productFeedViewModel;
        AnchorV3Param anchorV3ParamAl1;
        AnchorV3PromotionRequestParam requestParam;
        ProductFeedViewModel productFeedViewModel2;
        InnerFlowPageStyleDTO innerFlowPageStyleDTO;
        PageStyle pageStyle;
        C0DHV c0dhvLJIIIIZZ;
        C0DK2 c0dk2LJIILJJIL;
        ArrayList<SearchItem> arrayListLIZJ;
        C341300DJl c341300DJl = new C341300DJl("trending_words_click");
        C0DE8 c0de8 = (C0DE8) aCallableS27S0400000_7.l2;
        if (c0de8 != null && (c0dhvLJIIIIZZ = c0de8.LJIIIIZZ()) != null && (c0dk2LJIILJJIL = c0dhvLJIIIIZZ.LJIILJJIL()) != null && (arrayListLIZJ = c0dk2LJIILJJIL.LIZJ()) != null) {
            numValueOf = Integer.valueOf(arrayListLIZJ.indexOf((SearchItem) aCallableS27S0400000_7.l3));
        } else {
            numValueOf = null;
        }
        c341300DJl.a = numValueOf;
        c341300DJl.b = ((SearchItem) aCallableS27S0400000_7.l3).getKeyword();
        C0DE8 c0de82 = (C0DE8) aCallableS27S0400000_7.l2;
        if (c0de82 != null && (productFeedViewModel2 = c0de82.LJIJ) != null && (innerFlowPageStyleDTO = productFeedViewModel2.z) != null && (pageStyle = innerFlowPageStyleDTO.getPageStyle()) != null && pageStyle.searchCardWithPicture()) {
            str = "inflow_search_product_trending";
        } else {
            str = "inflow_search_product_trending_tag";
        }
        c341300DJl.d = str;
        C0DE8 c0de83 = (C0DE8) aCallableS27S0400000_7.l2;
        if (c0de83 != null) {
            str2 = c0de83.LJJII;
        } else {
            str2 = null;
        }
        c341300DJl.c = str2;
        String queryId = ((SearchItem) aCallableS27S0400000_7.l3).getQueryId();
        if (queryId == null) {
            queryId = "";
        }
        c341300DJl.e = queryId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("product_flow_page_");
        C0DE8 c0de84 = (C0DE8) aCallableS27S0400000_7.l2;
        if (c0de84 != null && (productFeedViewModel = c0de84.LJIJ) != null && (anchorV3ParamAl1 = productFeedViewModel.al1()) != null && (requestParam = anchorV3ParamAl1.getRequestParam()) != null) {
            sourcePage = requestParam.getSourcePage();
        } else {
            sourcePage = null;
        }
        sb.append(sourcePage);
        c341300DJl.f = StringBuilderCache.release(sb);
        C0DE8 c0de85 = (C0DE8) aCallableS27S0400000_7.l2;
        if (c0de85 != null) {
            str3 = c0de85.LJJI;
        } else {
            str3 = null;
        }
        c341300DJl.g = str3;
        if (c0de85 != null) {
            str4 = c0de85.LJJIFFI;
        } else {
            str4 = null;
        }
        c341300DJl.h = str4;
        SearchItem searchItem = (SearchItem) aCallableS27S0400000_7.l3;
        if (searchItem != null) {
            productId = searchItem.getProductId();
        } else {
            productId = null;
        }
        c341300DJl.i = String.valueOf(productId);
        Integer num = (Integer) aCallableS27S0400000_7.l0;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c341300DJl, (Context) aCallableS27S0400000_7.l1, null);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c341300DJl, (Context) aCallableS27S0400000_7.l1);
            }
        }
        c341300DJl.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c341300DJl.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c341300DJl;
    }

    public ACallableS27S0400000_7(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
