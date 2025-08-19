package Y;

import X.C0D93;
import X.C0DE8;
import X.C330200CqF;
import X.C339020DAr;
import X.C339030DAs;
import X.C340720DHf;
import X.InterfaceC330220CqH;
import android.content.Context;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Map;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class ACallableS0S1510000_7 implements Callable {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;
    public boolean z6;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS0S1510000_7 aCallableS0S1510000_7) {
        FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
        PromotionProductStruct promotionProductStruct = (PromotionProductStruct) aCallableS0S1510000_7.l3;
        C0DE8 c0de8 = (C0DE8) aCallableS0S1510000_7.l4;
        String str = aCallableS0S1510000_7.s0;
        boolean z = aCallableS0S1510000_7.z6;
        Map map = (Map) aCallableS0S1510000_7.l5;
        feedProductEventTracker.getClass();
        C340720DHf c340720DHfLJ = FeedProductEventTracker.LJ(promotionProductStruct, c0de8, str, z, map);
        Integer num = (Integer) aCallableS0S1510000_7.l1;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c340720DHfLJ, (Context) aCallableS0S1510000_7.l2, null);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c340720DHfLJ, (Context) aCallableS0S1510000_7.l2);
            }
        }
        c340720DHfLJ.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c340720DHfLJ.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c340720DHfLJ;
    }

    public static final Object call$1(ACallableS0S1510000_7 aCallableS0S1510000_7) {
        String strOptString;
        String str;
        String productId;
        PromotionProductBaseStruct baseInfo;
        JSONObject jSONObjectOrNull;
        C339020DAr c339020DAr = new C339020DAr();
        String entranceInfo = ((AnchorV3Param) aCallableS0S1510000_7.l3).getEntranceInfo();
        if (entranceInfo != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(entranceInfo)) != null) {
            strOptString = jSONObjectOrNull.optString("carrier_source");
        } else {
            strOptString = null;
        }
        c339020DAr.a = strOptString;
        c339020DAr.d = ((AnchorV3Param) aCallableS0S1510000_7.l3).getRequestParam().getItemId();
        c339020DAr.b = "product_flow_page";
        if (aCallableS0S1510000_7.z6) {
            str = "guess_you_like_product";
        } else {
            str = null;
        }
        c339020DAr.e = str;
        PromotionProductStruct promotionProductStruct = (PromotionProductStruct) aCallableS0S1510000_7.l4;
        if (promotionProductStruct != null && (baseInfo = promotionProductStruct.getBaseInfo()) != null) {
            productId = baseInfo.getProductId();
        } else {
            productId = null;
        }
        c339020DAr.c = productId;
        c339020DAr.f = "product_comment";
        c339020DAr.g = ((C0DE8) aCallableS0S1510000_7.l5).LJJIIJZLJL;
        String str2 = aCallableS0S1510000_7.s0;
        if (str2 != null && StringUtilsKt.takeIfNotEmpty(str2) != null) {
            String str3 = aCallableS0S1510000_7.s0;
            InterfaceC330220CqH.LIZ.getClass();
            c339020DAr.appendParam("btm_id", str3, C330200CqF.LIZIZ);
        }
        Integer num = (Integer) aCallableS0S1510000_7.l1;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c339020DAr, (Context) aCallableS0S1510000_7.l2, null);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c339020DAr, (Context) aCallableS0S1510000_7.l2);
            }
        }
        c339020DAr.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c339020DAr.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c339020DAr;
    }

    public static final Object call$2(ACallableS0S1510000_7 aCallableS0S1510000_7) {
        String strOptString;
        String str;
        String productId;
        PromotionProductBaseStruct baseInfo;
        JSONObject jSONObjectOrNull;
        C339030DAs c339030DAs = new C339030DAs();
        String entranceInfo = ((AnchorV3Param) aCallableS0S1510000_7.l3).getEntranceInfo();
        if (entranceInfo != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(entranceInfo)) != null) {
            strOptString = jSONObjectOrNull.optString("carrier_source");
        } else {
            strOptString = null;
        }
        c339030DAs.a = strOptString;
        c339030DAs.d = ((AnchorV3Param) aCallableS0S1510000_7.l3).getRequestParam().getItemId();
        c339030DAs.b = "product_flow_page";
        if (aCallableS0S1510000_7.z6) {
            str = "guess_you_like_product";
        } else {
            str = null;
        }
        c339030DAs.f = str;
        PromotionProductStruct promotionProductStruct = (PromotionProductStruct) aCallableS0S1510000_7.l4;
        if (promotionProductStruct != null && (baseInfo = promotionProductStruct.getBaseInfo()) != null) {
            productId = baseInfo.getProductId();
        } else {
            productId = null;
        }
        c339030DAs.c = productId;
        c339030DAs.e = ((AnchorV3Param) aCallableS0S1510000_7.l3).getAuthorId();
        c339030DAs.g = ((C0DE8) aCallableS0S1510000_7.l5).LJJIIJZLJL;
        String str2 = aCallableS0S1510000_7.s0;
        if (str2 != null && StringUtilsKt.takeIfNotEmpty(str2) != null) {
            String str3 = aCallableS0S1510000_7.s0;
            InterfaceC330220CqH.LIZ.getClass();
            c339030DAs.appendParam("btm_id", str3, C330200CqF.LIZIZ);
        }
        Integer num = (Integer) aCallableS0S1510000_7.l1;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c339030DAs, (Context) aCallableS0S1510000_7.l2, null);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c339030DAs, (Context) aCallableS0S1510000_7.l2);
            }
        }
        c339030DAs.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c339030DAs.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c339030DAs;
    }

    public ACallableS0S1510000_7(Object obj, Object obj2, Object obj3, Object obj4, String str, boolean z, Object obj5, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.l3 = obj3;
        this.l4 = obj4;
        this.s0 = str;
        this.z6 = z;
        this.l5 = obj5;
    }
}
