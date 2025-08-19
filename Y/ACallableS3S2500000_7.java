package Y;

import X.C0DBP;
import X.C0DE8;
import X.C330200CqF;
import X.C339620DCz;
import X.C341060DIn;
import X.InterfaceC330220CqH;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.api.anchorv3.ECLogExtraData;
import com.bytedance.android.shopping.feed.fullproductinflow.event.InflowFullProductTracker;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.concurrent.Callable;

/* loaded from: classes53.dex */
public class ACallableS3S2500000_7 implements Callable {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public String s0;
    public String s1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS3S2500000_7 aCallableS3S2500000_7) {
        String enterFrom;
        String enterFrom2;
        String enterFrom3;
        C0DBP c0dbpLIZLLL;
        ECLogExtraData logExtraData = ((AnchorV3Param) aCallableS3S2500000_7.l3).getLogExtraData();
        String str = "";
        if (logExtraData == null || (enterFrom = logExtraData.getEnterFrom()) == null) {
            enterFrom = "";
        }
        String strLIZJ = ((C0DE8) aCallableS3S2500000_7.l4).LIZJ();
        String strValueOf = String.valueOf(((C0DE8) aCallableS3S2500000_7.l4).LJIL);
        String str2 = aCallableS3S2500000_7.s0;
        if (str2 == null) {
            str2 = "";
        }
        String recommendInfo = ((Promotion) aCallableS3S2500000_7.l5).getRecommendInfo();
        String productId = null;
        if (recommendInfo == null && ((c0dbpLIZLLL = ((C0DE8) aCallableS3S2500000_7.l4).LIZLLL()) == null || (recommendInfo = c0dbpLIZLLL.LIZ()) == null)) {
            recommendInfo = "";
        }
        String str3 = ((C0DE8) aCallableS3S2500000_7.l4).LJIJJ;
        ECLogExtraData logExtraData2 = ((AnchorV3Param) aCallableS3S2500000_7.l3).getLogExtraData();
        if (logExtraData2 != null) {
            enterFrom2 = logExtraData2.getEnterFrom();
        } else {
            enterFrom2 = null;
        }
        ECLogExtraData logExtraData3 = ((AnchorV3Param) aCallableS3S2500000_7.l3).getLogExtraData();
        if (logExtraData3 != null) {
            enterFrom3 = logExtraData3.getEnterFrom();
        } else {
            enterFrom3 = null;
        }
        if (((C0DE8) aCallableS3S2500000_7.l4).LJIJJLI) {
            str = "guess_you_like_product";
        }
        String videoId = ((AnchorV3Param) aCallableS3S2500000_7.l3).getVideoId();
        PromotionProductBaseStruct baseInfo = ((PromotionProductStruct) aCallableS3S2500000_7.l6).getBaseInfo();
        if (baseInfo != null) {
            productId = baseInfo.getProductId();
        }
        C341060DIn c341060DIn = new C341060DIn(enterFrom, strLIZJ, strValueOf, str2, recommendInfo, str3, enterFrom2, str, enterFrom3, videoId, productId, null, null, null, aCallableS3S2500000_7.s1, null, null, null, null, null, null, null, null, 16740416);
        InflowFullProductTracker.LIZ.getClass();
        c341060DIn.appendParam(InflowFullProductTracker.LIZLLL());
        c341060DIn.appendParam("entrance_info", InflowFullProductTracker.LIZIZ((C339620DCz) aCallableS3S2500000_7.l2, InflowFullProductTracker.LIZLLL()));
        c341060DIn.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c341060DIn.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        c341060DIn.appendParam(InflowFullProductTracker.LIZ(((C339620DCz) aCallableS3S2500000_7.l2).LIZIZ()));
        c341060DIn.appendParam(InflowFullProductTracker.LJ());
        return c341060DIn;
    }

    public static final Object call$1(ACallableS3S2500000_7 aCallableS3S2500000_7) {
        String enterFrom;
        String enterFrom2;
        String enterFrom3;
        C0DBP c0dbpLIZLLL;
        ECLogExtraData logExtraData = ((AnchorV3Param) aCallableS3S2500000_7.l3).getLogExtraData();
        String str = "";
        if (logExtraData == null || (enterFrom = logExtraData.getEnterFrom()) == null) {
            enterFrom = "";
        }
        String strLIZJ = ((C0DE8) aCallableS3S2500000_7.l4).LIZJ();
        String strValueOf = String.valueOf(((C0DE8) aCallableS3S2500000_7.l4).LJIL);
        String str2 = aCallableS3S2500000_7.s0;
        if (str2 == null) {
            str2 = "";
        }
        String recommendInfo = ((Promotion) aCallableS3S2500000_7.l5).getRecommendInfo();
        String productId = null;
        if (recommendInfo == null && ((c0dbpLIZLLL = ((C0DE8) aCallableS3S2500000_7.l4).LIZLLL()) == null || (recommendInfo = c0dbpLIZLLL.LIZ()) == null)) {
            recommendInfo = "";
        }
        String str3 = ((C0DE8) aCallableS3S2500000_7.l4).LJIJJ;
        ECLogExtraData logExtraData2 = ((AnchorV3Param) aCallableS3S2500000_7.l3).getLogExtraData();
        if (logExtraData2 != null) {
            enterFrom2 = logExtraData2.getEnterFrom();
        } else {
            enterFrom2 = null;
        }
        ECLogExtraData logExtraData3 = ((AnchorV3Param) aCallableS3S2500000_7.l3).getLogExtraData();
        if (logExtraData3 != null) {
            enterFrom3 = logExtraData3.getEnterFrom();
        } else {
            enterFrom3 = null;
        }
        if (((C0DE8) aCallableS3S2500000_7.l4).LJIJJLI) {
            str = "guess_you_like_product";
        }
        String videoId = ((AnchorV3Param) aCallableS3S2500000_7.l3).getVideoId();
        PromotionProductBaseStruct baseInfo = ((PromotionProductStruct) aCallableS3S2500000_7.l6).getBaseInfo();
        if (baseInfo != null) {
            productId = baseInfo.getProductId();
        }
        C341060DIn c341060DIn = new C341060DIn(enterFrom, strLIZJ, strValueOf, str2, recommendInfo, str3, enterFrom2, str, enterFrom3, videoId, productId, null, null, null, aCallableS3S2500000_7.s1, null, null, null, null, null, null, null, null, 16740416);
        InflowFullProductTracker.LIZ.getClass();
        c341060DIn.appendParam(InflowFullProductTracker.LIZLLL());
        c341060DIn.appendParam("entrance_info", InflowFullProductTracker.LIZIZ((C339620DCz) aCallableS3S2500000_7.l2, InflowFullProductTracker.LIZLLL()));
        c341060DIn.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c341060DIn.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        c341060DIn.appendParam(InflowFullProductTracker.LIZ(((C339620DCz) aCallableS3S2500000_7.l2).LIZIZ()));
        c341060DIn.appendParam(InflowFullProductTracker.LJ());
        return c341060DIn;
    }

    public ACallableS3S2500000_7(C339620DCz c339620DCz, AnchorV3Param anchorV3Param, C0DE8 c0de8, String str, Promotion promotion, PromotionProductStruct promotionProductStruct, String str2, int i) {
        this.$t = i;
        this.l2 = c339620DCz;
        this.l3 = anchorV3Param;
        this.l4 = c0de8;
        this.s0 = str;
        this.l5 = promotion;
        this.l6 = promotionProductStruct;
        this.s1 = str2;
    }
}
