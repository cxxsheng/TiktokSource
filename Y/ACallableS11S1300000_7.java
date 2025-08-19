package Y;

import X.C0D93;
import X.C0DE8;
import X.C0DGE;
import X.C330200CqF;
import X.C339470DCk;
import X.C339620DCz;
import X.C341360DJr;
import X.C341710DLa;
import X.C341910DLu;
import X.InterfaceC330220CqH;
import android.content.Context;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.api.anchorv3.ECLogExtraData;
import com.bytedance.android.shopping.feed.fullproductinflow.event.InflowFullProductTracker;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Map;
import java.util.concurrent.Callable;

/* loaded from: classes53.dex */
public class ACallableS11S1300000_7 implements Callable {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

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
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS11S1300000_7 aCallableS11S1300000_7) {
        PromotionProductStruct promotionInfo;
        Promotion promotionLJFF;
        C0DE8 c0de8 = (C0DE8) aCallableS11S1300000_7.l3;
        if (c0de8 != null && (promotionLJFF = c0de8.LJFF()) != null) {
            promotionInfo = promotionLJFF.getPromotionInfo();
        } else {
            promotionInfo = null;
        }
        C0DGE c0dge = new C0DGE();
        c0dge.a = C339470DCk.LIZIZ(promotionInfo) ? 1 : 0;
        c0dge.b = C339470DCk.LIZ(promotionInfo);
        C0DE8 c0de82 = (C0DE8) aCallableS11S1300000_7.l3;
        if (c0de82 != null && c0de82.LJIJJLI) {
            c0dge.c = "guess_you_like_product";
        }
        c0dge.appendParam("btm_id", aCallableS11S1300000_7.s0);
        Integer num = (Integer) aCallableS11S1300000_7.l1;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c0dge, (Context) aCallableS11S1300000_7.l2, null);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c0dge, (Context) aCallableS11S1300000_7.l2);
            }
        }
        c0dge.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c0dge.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c0dge;
    }

    public static final Object call$1(ACallableS11S1300000_7 aCallableS11S1300000_7) {
        C341910DLu c341910DLu = new C341910DLu("inflow_redpacket_show");
        c341910DLu.a = aCallableS11S1300000_7.s0;
        C341710DLa c341710DLa = (C341710DLa) aCallableS11S1300000_7.l3;
        c341910DLu.b = c341710DLa.LIZ;
        c341910DLu.c = String.valueOf(c341710DLa.LIZIZ);
        C341710DLa c341710DLa2 = (C341710DLa) aCallableS11S1300000_7.l3;
        c341910DLu.d = c341710DLa2.LJFF;
        Map<String, String> map = c341710DLa2.LJII;
        if (map != null) {
            c341910DLu.appendExtraParams(map);
        }
        Integer num = (Integer) aCallableS11S1300000_7.l1;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c341910DLu, (Context) aCallableS11S1300000_7.l2, null);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c341910DLu, (Context) aCallableS11S1300000_7.l2);
            }
        }
        c341910DLu.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c341910DLu.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c341910DLu;
    }

    public static final Object call$2(ACallableS11S1300000_7 aCallableS11S1300000_7) {
        C341910DLu c341910DLu = new C341910DLu("inflow_redpacket_click");
        c341910DLu.a = aCallableS11S1300000_7.s0;
        C341710DLa c341710DLa = (C341710DLa) aCallableS11S1300000_7.l3;
        c341910DLu.b = c341710DLa.LIZ;
        c341910DLu.c = String.valueOf(c341710DLa.LIZIZ);
        C341710DLa c341710DLa2 = (C341710DLa) aCallableS11S1300000_7.l3;
        c341910DLu.d = c341710DLa2.LJFF;
        Map<String, String> map = c341710DLa2.LJII;
        if (map != null) {
            c341910DLu.appendExtraParams(map);
        }
        Integer num = (Integer) aCallableS11S1300000_7.l1;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c341910DLu, (Context) aCallableS11S1300000_7.l2, null);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c341910DLu, (Context) aCallableS11S1300000_7.l2);
            }
        }
        c341910DLu.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c341910DLu.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c341910DLu;
    }

    public static final Object call$3(ACallableS11S1300000_7 aCallableS11S1300000_7) {
        String enterFrom;
        ProductFeedViewModel productFeedViewModel;
        AnchorV3Param anchorV3ParamAl1;
        ECLogExtraData logExtraData;
        C341360DJr c341360DJr = new C341360DJr();
        c341360DJr.a = aCallableS11S1300000_7.s0;
        C0DE8 c0de8 = (C0DE8) aCallableS11S1300000_7.l3;
        if (c0de8 != null && (productFeedViewModel = c0de8.LJIJ) != null && (anchorV3ParamAl1 = productFeedViewModel.al1()) != null && (logExtraData = anchorV3ParamAl1.getLogExtraData()) != null) {
            enterFrom = logExtraData.getEnterFrom();
        } else {
            enterFrom = null;
        }
        c341360DJr.b = enterFrom;
        Integer num = (Integer) aCallableS11S1300000_7.l1;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c341360DJr, (Context) aCallableS11S1300000_7.l2, null);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c341360DJr, (Context) aCallableS11S1300000_7.l2);
            }
        }
        c341360DJr.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c341360DJr.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c341360DJr;
    }

    public static final Object call$4(ACallableS11S1300000_7 aCallableS11S1300000_7) {
        C0DGE c0dge = new C0DGE();
        c0dge.a = C339470DCk.LIZIZ((PromotionProductStruct) aCallableS11S1300000_7.l2) ? 1 : 0;
        c0dge.b = C339470DCk.LIZ((PromotionProductStruct) aCallableS11S1300000_7.l2);
        if (((C0DE8) aCallableS11S1300000_7.l3).LJIJJLI) {
            c0dge.c = "guess_you_like_product";
        }
        c0dge.appendParam("btm_id", aCallableS11S1300000_7.s0);
        InflowFullProductTracker.LIZ.getClass();
        c0dge.appendParam(InflowFullProductTracker.LIZLLL());
        c0dge.appendParam("entrance_info", InflowFullProductTracker.LIZIZ((C339620DCz) aCallableS11S1300000_7.l1, InflowFullProductTracker.LIZLLL()));
        c0dge.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c0dge.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        c0dge.appendParam(InflowFullProductTracker.LIZ(((C339620DCz) aCallableS11S1300000_7.l1).LIZIZ()));
        c0dge.appendParam(InflowFullProductTracker.LJ());
        return c0dge;
    }

    public static final Object call$5(ACallableS11S1300000_7 aCallableS11S1300000_7) {
        C0DGE c0dge = new C0DGE();
        c0dge.a = C339470DCk.LIZIZ((PromotionProductStruct) aCallableS11S1300000_7.l2) ? 1 : 0;
        c0dge.b = C339470DCk.LIZ((PromotionProductStruct) aCallableS11S1300000_7.l2);
        if (((C0DE8) aCallableS11S1300000_7.l3).LJIJJLI) {
            c0dge.c = "guess_you_like_product";
        }
        c0dge.appendParam("btm_id", aCallableS11S1300000_7.s0);
        InflowFullProductTracker.LIZ.getClass();
        c0dge.appendParam(InflowFullProductTracker.LIZLLL());
        c0dge.appendParam("entrance_info", InflowFullProductTracker.LIZIZ((C339620DCz) aCallableS11S1300000_7.l1, InflowFullProductTracker.LIZLLL()));
        c0dge.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c0dge.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        c0dge.appendParam(InflowFullProductTracker.LIZ(((C339620DCz) aCallableS11S1300000_7.l1).LIZIZ()));
        c0dge.appendParam(InflowFullProductTracker.LJ());
        return c0dge;
    }

    public ACallableS11S1300000_7(Context context, C0DE8 c0de8, Integer num, int i) {
        this.$t = i;
        this.l1 = num;
        this.l2 = context;
        this.s0 = "half_to_full";
        this.l3 = c0de8;
    }

    public ACallableS11S1300000_7(Object obj, Object obj2, Object obj3, String str, int i) {
        this.$t = i;
        this.l1 = obj3;
        this.l2 = obj;
        this.l3 = obj2;
        this.s0 = str;
    }
}
