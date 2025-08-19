package Y;

import X.C0D4L;
import X.C0D9W;
import X.C0DE8;
import X.C330200CqF;
import X.C338940DAj;
import X.C339620DCz;
import X.InterfaceC330220CqH;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductAuthorEntriesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductShopEntryStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.response.anchorv3.ShopBindAuthorDTO;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.feed.fullproductinflow.event.InflowFullProductTracker;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.concurrent.Callable;

/* loaded from: classes53.dex */
public class ACallableS0S7400000_7 implements Callable {
    public final int $t;
    public Object l10;
    public Object l7;
    public Object l8;
    public Object l9;
    public String s0 = "show_store_entrance";
    public String s1;
    public String s2;
    public String s3;
    public String s4;
    public String s5;
    public String s6;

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

    public static final Object call$0(ACallableS0S7400000_7 aCallableS0S7400000_7) {
        String authorId;
        String str;
        PromotionProductShopEntryStruct shopEntry;
        ShopBindAuthorDTO shopBindAuthor;
        C338940DAj c338940DAj = new C338940DAj(aCallableS0S7400000_7.s0);
        c338940DAj.f = C0D9W.LIZLLL((PromotionProductStruct) aCallableS0S7400000_7.l8);
        PromotionProductExtraStruct extraInfo = ((PromotionProductStruct) aCallableS0S7400000_7.l8).getExtraInfo();
        String shopId = null;
        if (extraInfo != null) {
            shopId = extraInfo.getShopId();
        }
        c338940DAj.g = shopId;
        c338940DAj.h = aCallableS0S7400000_7.s1;
        PromotionProductAuthorEntriesStruct entryInfo = ((PromotionProductStruct) aCallableS0S7400000_7.l8).getEntryInfo();
        if (entryInfo == null || (((shopEntry = entryInfo.getShopEntry()) == null || (authorId = shopEntry.getShopAuthorId()) == null) && ((shopBindAuthor = entryInfo.getShopBindAuthor()) == null || (authorId = shopBindAuthor.getAuthorId()) == null))) {
            authorId = "";
        }
        c338940DAj.b = authorId;
        c338940DAj.i = ((C0DE8) aCallableS0S7400000_7.l9).LJJIIJZLJL;
        if (StringUtilKt.isNotNullOrEmpty(aCallableS0S7400000_7.s2)) {
            str = aCallableS0S7400000_7.s2;
        } else if (((C0DE8) aCallableS0S7400000_7.l9).LJIJJLI) {
            str = "product_flow_page_102";
        } else {
            str = "product_flow_page_101";
        }
        c338940DAj.d = str;
        String str2 = aCallableS0S7400000_7.s3;
        if (str2 != null && StringUtilsKt.takeIfNotEmpty(str2) != null) {
            String str3 = aCallableS0S7400000_7.s3;
            InterfaceC330220CqH.LIZ.getClass();
            c338940DAj.appendParam("btm_id", str3, C330200CqF.LIZIZ);
        }
        c338940DAj.c = aCallableS0S7400000_7.s4;
        c338940DAj.k = aCallableS0S7400000_7.s5;
        c338940DAj.l = aCallableS0S7400000_7.s6;
        AnchorV3Param anchorV3Param = (AnchorV3Param) aCallableS0S7400000_7.l10;
        c338940DAj.j = anchorV3Param.getRequestParam().getSourcePage();
        C0D4L c0d4l = C0D4L.LIZ;
        String sourcePage = anchorV3Param.getRequestParam().getSourcePage();
        c0d4l.getClass();
        c338940DAj.e = C0D4L.LIZ(sourcePage);
        InflowFullProductTracker.LIZ.getClass();
        c338940DAj.appendParam(InflowFullProductTracker.LIZLLL());
        c338940DAj.appendParam("entrance_info", InflowFullProductTracker.LIZIZ((C339620DCz) aCallableS0S7400000_7.l7, InflowFullProductTracker.LIZLLL()));
        c338940DAj.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c338940DAj.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        c338940DAj.appendParam(InflowFullProductTracker.LIZ(((C339620DCz) aCallableS0S7400000_7.l7).LIZIZ()));
        c338940DAj.appendParam(InflowFullProductTracker.LJ());
        return c338940DAj;
    }

    public static final Object call$1(ACallableS0S7400000_7 aCallableS0S7400000_7) {
        String authorId;
        String str;
        PromotionProductShopEntryStruct shopEntry;
        ShopBindAuthorDTO shopBindAuthor;
        C338940DAj c338940DAj = new C338940DAj(aCallableS0S7400000_7.s0);
        c338940DAj.f = C0D9W.LIZLLL((PromotionProductStruct) aCallableS0S7400000_7.l8);
        PromotionProductExtraStruct extraInfo = ((PromotionProductStruct) aCallableS0S7400000_7.l8).getExtraInfo();
        String shopId = null;
        if (extraInfo != null) {
            shopId = extraInfo.getShopId();
        }
        c338940DAj.g = shopId;
        c338940DAj.h = aCallableS0S7400000_7.s1;
        PromotionProductAuthorEntriesStruct entryInfo = ((PromotionProductStruct) aCallableS0S7400000_7.l8).getEntryInfo();
        if (entryInfo == null || (((shopEntry = entryInfo.getShopEntry()) == null || (authorId = shopEntry.getShopAuthorId()) == null) && ((shopBindAuthor = entryInfo.getShopBindAuthor()) == null || (authorId = shopBindAuthor.getAuthorId()) == null))) {
            authorId = "";
        }
        c338940DAj.b = authorId;
        c338940DAj.i = ((C0DE8) aCallableS0S7400000_7.l9).LJJIIJZLJL;
        if (StringUtilKt.isNotNullOrEmpty(aCallableS0S7400000_7.s2)) {
            str = aCallableS0S7400000_7.s2;
        } else if (((C0DE8) aCallableS0S7400000_7.l9).LJIJJLI) {
            str = "product_flow_page_102";
        } else {
            str = "product_flow_page_101";
        }
        c338940DAj.d = str;
        String str2 = aCallableS0S7400000_7.s3;
        if (str2 != null && StringUtilsKt.takeIfNotEmpty(str2) != null) {
            String str3 = aCallableS0S7400000_7.s3;
            InterfaceC330220CqH.LIZ.getClass();
            c338940DAj.appendParam("btm_id", str3, C330200CqF.LIZIZ);
        }
        c338940DAj.c = aCallableS0S7400000_7.s4;
        c338940DAj.k = aCallableS0S7400000_7.s5;
        c338940DAj.l = aCallableS0S7400000_7.s6;
        AnchorV3Param anchorV3Param = (AnchorV3Param) aCallableS0S7400000_7.l10;
        c338940DAj.j = anchorV3Param.getRequestParam().getSourcePage();
        C0D4L c0d4l = C0D4L.LIZ;
        String sourcePage = anchorV3Param.getRequestParam().getSourcePage();
        c0d4l.getClass();
        c338940DAj.e = C0D4L.LIZ(sourcePage);
        InflowFullProductTracker.LIZ.getClass();
        c338940DAj.appendParam(InflowFullProductTracker.LIZLLL());
        c338940DAj.appendParam("entrance_info", InflowFullProductTracker.LIZIZ((C339620DCz) aCallableS0S7400000_7.l7, InflowFullProductTracker.LIZLLL()));
        c338940DAj.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c338940DAj.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        c338940DAj.appendParam(InflowFullProductTracker.LIZ(((C339620DCz) aCallableS0S7400000_7.l7).LIZIZ()));
        c338940DAj.appendParam(InflowFullProductTracker.LJ());
        return c338940DAj;
    }

    public ACallableS0S7400000_7(C339620DCz c339620DCz, PromotionProductStruct promotionProductStruct, String str, C0DE8 c0de8, String str2, String str3, String str4, String str5, String str6, AnchorV3Param anchorV3Param, int i) {
        this.$t = i;
        this.l7 = c339620DCz;
        this.l8 = promotionProductStruct;
        this.s1 = str;
        this.l9 = c0de8;
        this.s2 = str2;
        this.s3 = str3;
        this.s4 = str4;
        this.s5 = str5;
        this.s6 = str6;
        this.l10 = anchorV3Param;
    }
}
