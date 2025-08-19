package Y;

import X.C0DA4;
import X.C0DE8;
import X.C330200CqF;
import X.C339020DAr;
import X.C339620DCz;
import X.InterfaceC330220CqH;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.feed.fullproductinflow.event.InflowFullProductTracker;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class ACallableS0S2400000_7 implements Callable {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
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

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$0(ACallableS0S2400000_7 aCallableS0S2400000_7) {
        String strOptString;
        JSONObject jSONObjectOrNull;
        C0DA4 c0da4;
        String strOptString2;
        JSONObject jSONObjectOrNull2;
        String str = "guess_you_like_product";
        String productId = null;
        if (Intrinsics.areEqual(aCallableS0S2400000_7.s0, "show_comment_button")) {
            C339020DAr c339020DAr = new C339020DAr();
            String entranceInfo = ((AnchorV3Param) aCallableS0S2400000_7.l3).getEntranceInfo();
            if (entranceInfo != null && (jSONObjectOrNull2 = StringExtensionsKt.toJSONObjectOrNull(entranceInfo)) != null) {
                strOptString2 = jSONObjectOrNull2.optString("carrier_source");
            } else {
                strOptString2 = null;
            }
            c339020DAr.a = strOptString2;
            c339020DAr.d = ((AnchorV3Param) aCallableS0S2400000_7.l3).getRequestParam().getItemId();
            c339020DAr.b = "product_flow_page";
            if (!((C0DE8) aCallableS0S2400000_7.l4).LJIJJLI) {
                str = null;
            }
            c339020DAr.e = str;
            PromotionProductBaseStruct baseInfo = ((PromotionProductStruct) aCallableS0S2400000_7.l5).getBaseInfo();
            if (baseInfo != null) {
                productId = baseInfo.getProductId();
            }
            c339020DAr.c = productId;
            c339020DAr.f = "product_comment";
            c339020DAr.g = ((C0DE8) aCallableS0S2400000_7.l4).LJJIIJZLJL;
            String str2 = aCallableS0S2400000_7.s1;
            c0da4 = c339020DAr;
            if (str2 != null) {
                c0da4 = c339020DAr;
                if (StringUtilsKt.takeIfNotEmpty(str2) != null) {
                    String str3 = aCallableS0S2400000_7.s1;
                    InterfaceC330220CqH.LIZ.getClass();
                    c339020DAr.appendParam("btm_id", str3, C330200CqF.LIZIZ);
                    c0da4 = c339020DAr;
                }
            }
        } else {
            C0DA4 c0da42 = new C0DA4();
            c0da42.a = ((C0DE8) aCallableS0S2400000_7.l4).LJIJJ;
            String entranceInfo2 = ((AnchorV3Param) aCallableS0S2400000_7.l3).getEntranceInfo();
            if (entranceInfo2 != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(entranceInfo2)) != null) {
                strOptString = jSONObjectOrNull.optString("carrier_source");
            } else {
                strOptString = null;
            }
            c0da42.b = strOptString;
            c0da42.e = ((AnchorV3Param) aCallableS0S2400000_7.l3).getRequestParam().getItemId();
            c0da42.c = "product_flow_page";
            if (!((C0DE8) aCallableS0S2400000_7.l4).LJIJJLI) {
                str = null;
            }
            c0da42.f = str;
            PromotionProductBaseStruct baseInfo2 = ((PromotionProductStruct) aCallableS0S2400000_7.l5).getBaseInfo();
            if (baseInfo2 != null) {
                productId = baseInfo2.getProductId();
            }
            c0da42.d = productId;
            c0da42.g = ((C0DE8) aCallableS0S2400000_7.l4).LJJIIJZLJL;
            String str4 = aCallableS0S2400000_7.s1;
            c0da4 = c0da42;
            if (str4 != null) {
                c0da4 = c0da42;
                if (StringUtilsKt.takeIfNotEmpty(str4) != null) {
                    String str5 = aCallableS0S2400000_7.s1;
                    InterfaceC330220CqH.LIZ.getClass();
                    c0da42.appendParam("btm_id", str5, C330200CqF.LIZIZ);
                    c0da4 = c0da42;
                }
            }
        }
        InflowFullProductTracker.LIZ.getClass();
        c0da4.appendParam(InflowFullProductTracker.LIZLLL());
        c0da4.appendParam("entrance_info", InflowFullProductTracker.LIZIZ((C339620DCz) aCallableS0S2400000_7.l2, InflowFullProductTracker.LIZLLL()));
        c0da4.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c0da4.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        c0da4.appendParam(InflowFullProductTracker.LIZ(((C339620DCz) aCallableS0S2400000_7.l2).LIZIZ()));
        c0da4.appendParam(InflowFullProductTracker.LJ());
        return c0da4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$1(ACallableS0S2400000_7 aCallableS0S2400000_7) {
        String strOptString;
        JSONObject jSONObjectOrNull;
        C0DA4 c0da4;
        String strOptString2;
        JSONObject jSONObjectOrNull2;
        String str = "guess_you_like_product";
        String productId = null;
        if (Intrinsics.areEqual(aCallableS0S2400000_7.s0, "show_comment_button")) {
            C339020DAr c339020DAr = new C339020DAr();
            String entranceInfo = ((AnchorV3Param) aCallableS0S2400000_7.l3).getEntranceInfo();
            if (entranceInfo != null && (jSONObjectOrNull2 = StringExtensionsKt.toJSONObjectOrNull(entranceInfo)) != null) {
                strOptString2 = jSONObjectOrNull2.optString("carrier_source");
            } else {
                strOptString2 = null;
            }
            c339020DAr.a = strOptString2;
            c339020DAr.d = ((AnchorV3Param) aCallableS0S2400000_7.l3).getRequestParam().getItemId();
            c339020DAr.b = "product_flow_page";
            if (!((C0DE8) aCallableS0S2400000_7.l4).LJIJJLI) {
                str = null;
            }
            c339020DAr.e = str;
            PromotionProductBaseStruct baseInfo = ((PromotionProductStruct) aCallableS0S2400000_7.l5).getBaseInfo();
            if (baseInfo != null) {
                productId = baseInfo.getProductId();
            }
            c339020DAr.c = productId;
            c339020DAr.f = "product_comment";
            c339020DAr.g = ((C0DE8) aCallableS0S2400000_7.l4).LJJIIJZLJL;
            String str2 = aCallableS0S2400000_7.s1;
            c0da4 = c339020DAr;
            if (str2 != null) {
                c0da4 = c339020DAr;
                if (StringUtilsKt.takeIfNotEmpty(str2) != null) {
                    String str3 = aCallableS0S2400000_7.s1;
                    InterfaceC330220CqH.LIZ.getClass();
                    c339020DAr.appendParam("btm_id", str3, C330200CqF.LIZIZ);
                    c0da4 = c339020DAr;
                }
            }
        } else {
            C0DA4 c0da42 = new C0DA4();
            c0da42.a = ((C0DE8) aCallableS0S2400000_7.l4).LJIJJ;
            String entranceInfo2 = ((AnchorV3Param) aCallableS0S2400000_7.l3).getEntranceInfo();
            if (entranceInfo2 != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(entranceInfo2)) != null) {
                strOptString = jSONObjectOrNull.optString("carrier_source");
            } else {
                strOptString = null;
            }
            c0da42.b = strOptString;
            c0da42.e = ((AnchorV3Param) aCallableS0S2400000_7.l3).getRequestParam().getItemId();
            c0da42.c = "product_flow_page";
            if (!((C0DE8) aCallableS0S2400000_7.l4).LJIJJLI) {
                str = null;
            }
            c0da42.f = str;
            PromotionProductBaseStruct baseInfo2 = ((PromotionProductStruct) aCallableS0S2400000_7.l5).getBaseInfo();
            if (baseInfo2 != null) {
                productId = baseInfo2.getProductId();
            }
            c0da42.d = productId;
            c0da42.g = ((C0DE8) aCallableS0S2400000_7.l4).LJJIIJZLJL;
            String str4 = aCallableS0S2400000_7.s1;
            c0da4 = c0da42;
            if (str4 != null) {
                c0da4 = c0da42;
                if (StringUtilsKt.takeIfNotEmpty(str4) != null) {
                    String str5 = aCallableS0S2400000_7.s1;
                    InterfaceC330220CqH.LIZ.getClass();
                    c0da42.appendParam("btm_id", str5, C330200CqF.LIZIZ);
                    c0da4 = c0da42;
                }
            }
        }
        InflowFullProductTracker.LIZ.getClass();
        c0da4.appendParam(InflowFullProductTracker.LIZLLL());
        c0da4.appendParam("entrance_info", InflowFullProductTracker.LIZIZ((C339620DCz) aCallableS0S2400000_7.l2, InflowFullProductTracker.LIZLLL()));
        c0da4.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c0da4.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        c0da4.appendParam(InflowFullProductTracker.LIZ(((C339620DCz) aCallableS0S2400000_7.l2).LIZIZ()));
        c0da4.appendParam(InflowFullProductTracker.LJ());
        return c0da4;
    }

    public ACallableS0S2400000_7(C339620DCz c339620DCz, String str, AnchorV3Param anchorV3Param, C0DE8 c0de8, PromotionProductStruct promotionProductStruct, String str2, int i) {
        this.$t = i;
        this.l2 = c339620DCz;
        this.s0 = str;
        this.l3 = anchorV3Param;
        this.l4 = c0de8;
        this.l5 = promotionProductStruct;
        this.s1 = str2;
    }
}
