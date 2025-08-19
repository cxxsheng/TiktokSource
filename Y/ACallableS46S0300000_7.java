package Y;

import X.C0D93;
import X.C0DBP;
import X.C0DE8;
import X.C0DHV;
import X.C0DK2;
import X.C330200CqF;
import X.C332620Cu9;
import X.C334630CxO;
import X.C339620DCz;
import X.C341070DIo;
import X.C341320DJn;
import X.C341890DLs;
import X.C341900DLt;
import X.C341910DLu;
import X.C350090DhE;
import X.C350170DhM;
import X.C350240DhT;
import X.C350280DhX;
import X.C350410Dhk;
import X.C352510Dl8;
import X.InterfaceC330220CqH;
import android.content.Context;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.anchorv3.guessulike.model.ItemCardProductStruct;
import com.bytedance.android.shopping.anchorv3.guessulike.model.ItemCardRecommendReasonStruct;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParam;
import com.bytedance.android.shopping.anchorv3.repository.dto.InnerFlowPageStyleDTO;
import com.bytedance.android.shopping.anchorv3.repository.dto.PageStyle;
import com.bytedance.android.shopping.api.anchorv3.ECLogExtraData;
import com.bytedance.android.shopping.buynow.cache.UltimateBuyCacheQueryHelper;
import com.bytedance.android.shopping.feed.fullproductinflow.event.InflowFullProductTracker;
import com.bytedance.android.shopping.feed.resourcecard.model.SearchItem;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class ACallableS46S0300000_7 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static final Object call$0(ACallableS46S0300000_7 aCallableS46S0300000_7) {
        C341910DLu c341910DLu = new C341910DLu("inflow_redpacket_close");
        C341890DLs c341890DLs = (C341890DLs) aCallableS46S0300000_7.l2;
        c341910DLu.a = c341890DLs.f1509t;
        c341910DLu.b = c341890DLs.u;
        c341910DLu.c = c341890DLs.v;
        c341910DLu.d = c341890DLs.w;
        Map<String, String> map = c341890DLs.x;
        if (map != null) {
            c341910DLu.appendExtraParams(map);
        }
        Integer num = (Integer) aCallableS46S0300000_7.l0;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c341910DLu, (Context) aCallableS46S0300000_7.l1, null);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c341910DLu, (Context) aCallableS46S0300000_7.l1);
            }
        }
        c341910DLu.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c341910DLu.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c341910DLu;
    }

    public static final Object call$1(ACallableS46S0300000_7 aCallableS46S0300000_7) {
        C341910DLu c341910DLu = new C341910DLu("inflow_redpacket_close");
        c341910DLu.a = ((C341900DLt) aCallableS46S0300000_7.l2).getAwemeid();
        c341910DLu.b = ((C341900DLt) aCallableS46S0300000_7.l2).getAmount();
        c341910DLu.c = ((C341900DLt) aCallableS46S0300000_7.l2).getExpired_minute();
        Integer num = (Integer) aCallableS46S0300000_7.l0;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c341910DLu, (Context) aCallableS46S0300000_7.l1, null);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c341910DLu, (Context) aCallableS46S0300000_7.l1);
            }
        }
        c341910DLu.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c341910DLu.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c341910DLu;
    }

    public static final Object call$2(ACallableS46S0300000_7 aCallableS46S0300000_7) {
        String productId;
        ItemCardProductStruct itemCardProductStructLJFF;
        C334630CxO c334630CxO = new C334630CxO();
        c334630CxO.a = "product_detail_guessyoulike";
        c334630CxO.b = String.valueOf((Integer) aCallableS46S0300000_7.l0);
        C332620Cu9 c332620Cu9 = (C332620Cu9) aCallableS46S0300000_7.l1;
        String rankId = null;
        if (c332620Cu9 != null && (itemCardProductStructLJFF = c332620Cu9.LJFF()) != null) {
            productId = itemCardProductStructLJFF.getProductId();
        } else {
            productId = null;
        }
        c334630CxO.d = productId;
        ItemCardRecommendReasonStruct itemCardRecommendReasonStruct = (ItemCardRecommendReasonStruct) aCallableS46S0300000_7.l2;
        if (itemCardRecommendReasonStruct != null) {
            rankId = itemCardRecommendReasonStruct.getRankId();
        }
        c334630CxO.c = rankId;
        c334630CxO.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c334630CxO.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c334630CxO;
    }

    public static final Object call$3(ACallableS46S0300000_7 aCallableS46S0300000_7) {
        int i;
        String str;
        C350280DhX c350280DhX = (C350280DhX) aCallableS46S0300000_7.l0;
        if (c350280DhX != null) {
            UltimateBuyCacheQueryHelper ultimateBuyCacheQueryHelper = (UltimateBuyCacheQueryHelper) aCallableS46S0300000_7.l1;
            C350090DhE c350090DhE = (C350090DhE) aCallableS46S0300000_7.l2;
            if (ultimateBuyCacheQueryHelper != null) {
                C350170DhM c350170DhM = c350090DhE.LIZIZ;
                if (c350170DhM == null || (str = c350170DhM.LIZ) == null) {
                    str = "";
                }
                ultimateBuyCacheQueryHelper.LJ = new C352510Dl8(str, c350280DhX.LIZIZ, c350280DhX.LIZ, true, null, null, c350280DhX.LIZLLL, true, c350280DhX.LJ, 16);
            }
            C350410Dhk c350410Dhk = c350280DhX.LIZ;
            String str2 = c350280DhX.LIZIZ;
            int i2 = c350280DhX.LIZLLL;
            if (c350280DhX.LJ) {
                i = 1;
            } else {
                i = 2;
            }
            Observable observableJust = Observable.just(new C350240DhT(c350410Dhk, str2, i2, i));
            if (observableJust != null) {
                return observableJust;
            }
        }
        return Observable.empty();
    }

    public static final Object call$4(ACallableS46S0300000_7 aCallableS46S0300000_7) {
        String str;
        Integer numValueOf;
        String str2;
        String sourcePage;
        String str3;
        String str4;
        ProductFeedViewModel productFeedViewModel;
        AnchorV3Param anchorV3ParamAl1;
        AnchorV3PromotionRequestParam requestParam;
        ProductFeedViewModel productFeedViewModel2;
        InnerFlowPageStyleDTO innerFlowPageStyleDTO;
        PageStyle pageStyle;
        C0DHV c0dhvLJIIIIZZ;
        C0DK2 c0dk2LJIILJJIL;
        ArrayList<SearchItem> arrayListLIZJ;
        C341320DJn c341320DJn = new C341320DJn();
        C0DE8 c0de8 = (C0DE8) aCallableS46S0300000_7.l2;
        if (c0de8 != null) {
            str = c0de8.LJJII;
        } else {
            str = null;
        }
        c341320DJn.b = str;
        if (c0de8 != null && (c0dhvLJIIIIZZ = c0de8.LJIIIIZZ()) != null && (c0dk2LJIILJJIL = c0dhvLJIIIIZZ.LJIILJJIL()) != null && (arrayListLIZJ = c0dk2LJIILJJIL.LIZJ()) != null) {
            numValueOf = Integer.valueOf(arrayListLIZJ.size());
        } else {
            numValueOf = null;
        }
        c341320DJn.a = numValueOf;
        C0DE8 c0de82 = (C0DE8) aCallableS46S0300000_7.l2;
        if (c0de82 != null && (productFeedViewModel2 = c0de82.LJIJ) != null && (innerFlowPageStyleDTO = productFeedViewModel2.z) != null && (pageStyle = innerFlowPageStyleDTO.getPageStyle()) != null && pageStyle.searchCardWithPicture()) {
            str2 = "inflow_search_product_trending";
        } else {
            str2 = "inflow_search_product_trending_tag";
        }
        c341320DJn.c = str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("product_flow_page_");
        C0DE8 c0de83 = (C0DE8) aCallableS46S0300000_7.l2;
        if (c0de83 != null && (productFeedViewModel = c0de83.LJIJ) != null && (anchorV3ParamAl1 = productFeedViewModel.al1()) != null && (requestParam = anchorV3ParamAl1.getRequestParam()) != null) {
            sourcePage = requestParam.getSourcePage();
        } else {
            sourcePage = null;
        }
        sb.append(sourcePage);
        c341320DJn.d = StringBuilderCache.release(sb);
        C0DE8 c0de84 = (C0DE8) aCallableS46S0300000_7.l2;
        if (c0de84 != null) {
            str3 = c0de84.LJJI;
        } else {
            str3 = null;
        }
        c341320DJn.e = str3;
        if (c0de84 != null) {
            str4 = c0de84.LJJIFFI;
        } else {
            str4 = null;
        }
        c341320DJn.f = str4;
        Integer num = (Integer) aCallableS46S0300000_7.l0;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c341320DJn, (Context) aCallableS46S0300000_7.l1, null);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c341320DJn, (Context) aCallableS46S0300000_7.l1);
            }
        }
        c341320DJn.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c341320DJn.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c341320DJn;
    }

    public static final Object call$5(ACallableS46S0300000_7 aCallableS46S0300000_7) {
        String enterFrom;
        String strLIZ;
        String enterFrom2;
        JSONObject jSONObjectOrNull;
        ECLogExtraData logExtraData = ((AnchorV3Param) aCallableS46S0300000_7.l1).getLogExtraData();
        String str = "";
        if (logExtraData == null || (enterFrom = logExtraData.getEnterFrom()) == null) {
            enterFrom = "";
        }
        String strLIZJ = ((C0DE8) aCallableS46S0300000_7.l2).LIZJ();
        String strValueOf = String.valueOf(((C0DE8) aCallableS46S0300000_7.l2).LJIL);
        C0DBP c0dbpLIZLLL = ((C0DE8) aCallableS46S0300000_7.l2).LIZLLL();
        if (c0dbpLIZLLL == null || (strLIZ = c0dbpLIZLLL.LIZ()) == null) {
            strLIZ = "";
        }
        String str2 = ((C0DE8) aCallableS46S0300000_7.l2).LJIJJ;
        String videoId = ((AnchorV3Param) aCallableS46S0300000_7.l1).getVideoId();
        ECLogExtraData logExtraData2 = ((AnchorV3Param) aCallableS46S0300000_7.l1).getLogExtraData();
        String strOptString = null;
        if (logExtraData2 != null) {
            enterFrom2 = logExtraData2.getEnterFrom();
        } else {
            enterFrom2 = null;
        }
        if (((C0DE8) aCallableS46S0300000_7.l2).LJIJJLI) {
            str = "guess_you_like_product";
        }
        String entranceInfo = ((AnchorV3Param) aCallableS46S0300000_7.l1).getEntranceInfo();
        if (entranceInfo != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(entranceInfo)) != null) {
            strOptString = jSONObjectOrNull.optString("previous_page");
        }
        C341070DIo c341070DIo = new C341070DIo(enterFrom, strLIZJ, strValueOf, strLIZ, str2, strOptString, videoId, str, enterFrom2);
        InflowFullProductTracker.LIZ.getClass();
        c341070DIo.appendParam(InflowFullProductTracker.LIZLLL());
        c341070DIo.appendParam("entrance_info", InflowFullProductTracker.LIZIZ((C339620DCz) aCallableS46S0300000_7.l0, InflowFullProductTracker.LIZLLL()));
        c341070DIo.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c341070DIo.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        c341070DIo.appendParam(InflowFullProductTracker.LIZ(((C339620DCz) aCallableS46S0300000_7.l0).LIZIZ()));
        c341070DIo.appendParam(InflowFullProductTracker.LJ());
        return c341070DIo;
    }

    public static final Object call$6(ACallableS46S0300000_7 aCallableS46S0300000_7) {
        String enterFrom;
        String strLIZ;
        String enterFrom2;
        JSONObject jSONObjectOrNull;
        ECLogExtraData logExtraData = ((AnchorV3Param) aCallableS46S0300000_7.l1).getLogExtraData();
        String str = "";
        if (logExtraData == null || (enterFrom = logExtraData.getEnterFrom()) == null) {
            enterFrom = "";
        }
        String strLIZJ = ((C0DE8) aCallableS46S0300000_7.l2).LIZJ();
        String strValueOf = String.valueOf(((C0DE8) aCallableS46S0300000_7.l2).LJIL);
        C0DBP c0dbpLIZLLL = ((C0DE8) aCallableS46S0300000_7.l2).LIZLLL();
        if (c0dbpLIZLLL == null || (strLIZ = c0dbpLIZLLL.LIZ()) == null) {
            strLIZ = "";
        }
        String str2 = ((C0DE8) aCallableS46S0300000_7.l2).LJIJJ;
        String videoId = ((AnchorV3Param) aCallableS46S0300000_7.l1).getVideoId();
        ECLogExtraData logExtraData2 = ((AnchorV3Param) aCallableS46S0300000_7.l1).getLogExtraData();
        String strOptString = null;
        if (logExtraData2 != null) {
            enterFrom2 = logExtraData2.getEnterFrom();
        } else {
            enterFrom2 = null;
        }
        if (((C0DE8) aCallableS46S0300000_7.l2).LJIJJLI) {
            str = "guess_you_like_product";
        }
        String entranceInfo = ((AnchorV3Param) aCallableS46S0300000_7.l1).getEntranceInfo();
        if (entranceInfo != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(entranceInfo)) != null) {
            strOptString = jSONObjectOrNull.optString("previous_page");
        }
        C341070DIo c341070DIo = new C341070DIo(enterFrom, strLIZJ, strValueOf, strLIZ, str2, strOptString, videoId, str, enterFrom2);
        InflowFullProductTracker.LIZ.getClass();
        c341070DIo.appendParam(InflowFullProductTracker.LIZLLL());
        c341070DIo.appendParam("entrance_info", InflowFullProductTracker.LIZIZ((C339620DCz) aCallableS46S0300000_7.l0, InflowFullProductTracker.LIZLLL()));
        c341070DIo.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c341070DIo.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        c341070DIo.appendParam(InflowFullProductTracker.LIZ(((C339620DCz) aCallableS46S0300000_7.l0).LIZIZ()));
        c341070DIo.appendParam(InflowFullProductTracker.LJ());
        return c341070DIo;
    }

    public ACallableS46S0300000_7(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
