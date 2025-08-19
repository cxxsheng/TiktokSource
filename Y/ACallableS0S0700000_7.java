package Y;

import X.C0DDK;
import X.C0DDL;
import X.C0DE8;
import X.C330200CqF;
import X.C339620DCz;
import X.InterfaceC330220CqH;
import com.bytedance.android.ec.model.response.anchorv3.ProductLeaderBoardEntryStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductAuthorEntriesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.api.anchorv3.ECLogExtraData;
import com.bytedance.android.shopping.feed.fullproductinflow.event.InflowFullProductTracker;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Ref;

/* loaded from: classes53.dex */
public class ACallableS0S0700000_7 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;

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
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$0(ACallableS0S0700000_7 aCallableS0S0700000_7) {
        String eComEntranceForm;
        String promotionId;
        Integer promotionSource;
        String str;
        String productId;
        ProductLeaderBoardEntryStruct leaderBoardEntry;
        Integer rank;
        C0DDL c0ddl = new C0DDL();
        c0ddl.a = "product_flow_page";
        String str2 = "";
        if (((C0DE8) aCallableS0S0700000_7.l1).LJIJJLI) {
            eComEntranceForm = "guess_you_like";
        } else {
            ECLogExtraData logExtraData = ((AnchorV3Param) aCallableS0S0700000_7.l2).getLogExtraData();
            if (logExtraData == null || (eComEntranceForm = logExtraData.getEComEntranceForm()) == null) {
                eComEntranceForm = "";
            }
        }
        c0ddl.b = eComEntranceForm;
        c0ddl.c = String.valueOf(((C0DE8) aCallableS0S0700000_7.l1).LJIL);
        PromotionProductBaseStruct baseInfo = ((PromotionProductStruct) aCallableS0S0700000_7.l3).getBaseInfo();
        if (baseInfo == null || (promotionId = baseInfo.getPromotionId()) == null) {
            promotionId = "";
        }
        c0ddl.d = promotionId;
        PromotionProductBaseStruct baseInfo2 = ((PromotionProductStruct) aCallableS0S0700000_7.l3).getBaseInfo();
        String string = null;
        if (baseInfo2 != null) {
            promotionSource = baseInfo2.getPromotionSource();
        } else {
            promotionSource = null;
        }
        c0ddl.e = String.valueOf(promotionSource);
        c0ddl.f = (String) ((Ref.ObjectRef) aCallableS0S0700000_7.l4).element;
        if (!((C0DE8) aCallableS0S0700000_7.l1).LJIJJLI) {
            str = "";
        } else {
            str = "guess_you_like_product";
        }
        c0ddl.g = str;
        c0ddl.h = "product_card";
        PromotionProductAuthorEntriesStruct entryInfo = ((PromotionProductStruct) aCallableS0S0700000_7.l3).getEntryInfo();
        if (entryInfo != null && (leaderBoardEntry = entryInfo.getLeaderBoardEntry()) != null && (rank = leaderBoardEntry.getRank()) != null) {
            string = rank.toString();
        }
        c0ddl.i = string;
        c0ddl.j = (String) ((Ref.ObjectRef) aCallableS0S0700000_7.l5).element;
        c0ddl.k = (String) ((Ref.ObjectRef) aCallableS0S0700000_7.l6).element;
        PromotionProductBaseStruct baseInfo3 = ((PromotionProductStruct) aCallableS0S0700000_7.l3).getBaseInfo();
        if (baseInfo3 != null && (productId = baseInfo3.getProductId()) != null) {
            str2 = productId;
        }
        c0ddl.l = str2;
        InflowFullProductTracker.LIZ.getClass();
        c0ddl.appendParam(InflowFullProductTracker.LIZLLL());
        c0ddl.appendParam("entrance_info", InflowFullProductTracker.LIZIZ((C339620DCz) aCallableS0S0700000_7.l0, InflowFullProductTracker.LIZLLL()));
        c0ddl.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c0ddl.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        c0ddl.appendParam(InflowFullProductTracker.LIZ(((C339620DCz) aCallableS0S0700000_7.l0).LIZIZ()));
        c0ddl.appendParam(InflowFullProductTracker.LJ());
        return c0ddl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$1(ACallableS0S0700000_7 aCallableS0S0700000_7) {
        String eComEntranceForm;
        String promotionId;
        Integer promotionSource;
        String str;
        String productId;
        ProductLeaderBoardEntryStruct leaderBoardEntry;
        Integer rank;
        C0DDL c0ddl = new C0DDL();
        c0ddl.a = "product_flow_page";
        String str2 = "";
        if (((C0DE8) aCallableS0S0700000_7.l1).LJIJJLI) {
            eComEntranceForm = "guess_you_like";
        } else {
            ECLogExtraData logExtraData = ((AnchorV3Param) aCallableS0S0700000_7.l2).getLogExtraData();
            if (logExtraData == null || (eComEntranceForm = logExtraData.getEComEntranceForm()) == null) {
                eComEntranceForm = "";
            }
        }
        c0ddl.b = eComEntranceForm;
        c0ddl.c = String.valueOf(((C0DE8) aCallableS0S0700000_7.l1).LJIL);
        PromotionProductBaseStruct baseInfo = ((PromotionProductStruct) aCallableS0S0700000_7.l3).getBaseInfo();
        if (baseInfo == null || (promotionId = baseInfo.getPromotionId()) == null) {
            promotionId = "";
        }
        c0ddl.d = promotionId;
        PromotionProductBaseStruct baseInfo2 = ((PromotionProductStruct) aCallableS0S0700000_7.l3).getBaseInfo();
        String string = null;
        if (baseInfo2 != null) {
            promotionSource = baseInfo2.getPromotionSource();
        } else {
            promotionSource = null;
        }
        c0ddl.e = String.valueOf(promotionSource);
        c0ddl.f = (String) ((Ref.ObjectRef) aCallableS0S0700000_7.l4).element;
        if (!((C0DE8) aCallableS0S0700000_7.l1).LJIJJLI) {
            str = "";
        } else {
            str = "guess_you_like_product";
        }
        c0ddl.g = str;
        c0ddl.h = "product_card";
        PromotionProductAuthorEntriesStruct entryInfo = ((PromotionProductStruct) aCallableS0S0700000_7.l3).getEntryInfo();
        if (entryInfo != null && (leaderBoardEntry = entryInfo.getLeaderBoardEntry()) != null && (rank = leaderBoardEntry.getRank()) != null) {
            string = rank.toString();
        }
        c0ddl.i = string;
        c0ddl.j = (String) ((Ref.ObjectRef) aCallableS0S0700000_7.l5).element;
        c0ddl.k = (String) ((Ref.ObjectRef) aCallableS0S0700000_7.l6).element;
        PromotionProductBaseStruct baseInfo3 = ((PromotionProductStruct) aCallableS0S0700000_7.l3).getBaseInfo();
        if (baseInfo3 != null && (productId = baseInfo3.getProductId()) != null) {
            str2 = productId;
        }
        c0ddl.l = str2;
        InflowFullProductTracker.LIZ.getClass();
        c0ddl.appendParam(InflowFullProductTracker.LIZLLL());
        c0ddl.appendParam("entrance_info", InflowFullProductTracker.LIZIZ((C339620DCz) aCallableS0S0700000_7.l0, InflowFullProductTracker.LIZLLL()));
        c0ddl.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c0ddl.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        c0ddl.appendParam(InflowFullProductTracker.LIZ(((C339620DCz) aCallableS0S0700000_7.l0).LIZIZ()));
        c0ddl.appendParam(InflowFullProductTracker.LJ());
        return c0ddl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$2(ACallableS0S0700000_7 aCallableS0S0700000_7) {
        String eComEntranceForm;
        String promotionId;
        Integer promotionSource;
        String str;
        String productId;
        ProductLeaderBoardEntryStruct leaderBoardEntry;
        Integer rank;
        C0DDK c0ddk = new C0DDK();
        c0ddk.a = "product_flow_page";
        String str2 = "";
        if (((C0DE8) aCallableS0S0700000_7.l1).LJIJJLI) {
            eComEntranceForm = "guess_you_like";
        } else {
            ECLogExtraData logExtraData = ((AnchorV3Param) aCallableS0S0700000_7.l2).getLogExtraData();
            if (logExtraData == null || (eComEntranceForm = logExtraData.getEComEntranceForm()) == null) {
                eComEntranceForm = "";
            }
        }
        c0ddk.b = eComEntranceForm;
        c0ddk.c = String.valueOf(((C0DE8) aCallableS0S0700000_7.l1).LJIL);
        PromotionProductBaseStruct baseInfo = ((PromotionProductStruct) aCallableS0S0700000_7.l3).getBaseInfo();
        if (baseInfo == null || (promotionId = baseInfo.getPromotionId()) == null) {
            promotionId = "";
        }
        c0ddk.d = promotionId;
        PromotionProductBaseStruct baseInfo2 = ((PromotionProductStruct) aCallableS0S0700000_7.l3).getBaseInfo();
        String string = null;
        if (baseInfo2 != null) {
            promotionSource = baseInfo2.getPromotionSource();
        } else {
            promotionSource = null;
        }
        c0ddk.e = String.valueOf(promotionSource);
        c0ddk.f = (String) ((Ref.ObjectRef) aCallableS0S0700000_7.l4).element;
        if (!((C0DE8) aCallableS0S0700000_7.l1).LJIJJLI) {
            str = "";
        } else {
            str = "guess_you_like_product";
        }
        c0ddk.g = str;
        c0ddk.h = "product_card";
        PromotionProductAuthorEntriesStruct entryInfo = ((PromotionProductStruct) aCallableS0S0700000_7.l3).getEntryInfo();
        if (entryInfo != null && (leaderBoardEntry = entryInfo.getLeaderBoardEntry()) != null && (rank = leaderBoardEntry.getRank()) != null) {
            string = rank.toString();
        }
        c0ddk.i = string;
        c0ddk.j = (String) ((Ref.ObjectRef) aCallableS0S0700000_7.l5).element;
        c0ddk.k = (String) ((Ref.ObjectRef) aCallableS0S0700000_7.l6).element;
        PromotionProductBaseStruct baseInfo3 = ((PromotionProductStruct) aCallableS0S0700000_7.l3).getBaseInfo();
        if (baseInfo3 != null && (productId = baseInfo3.getProductId()) != null) {
            str2 = productId;
        }
        c0ddk.l = str2;
        InflowFullProductTracker.LIZ.getClass();
        c0ddk.appendParam(InflowFullProductTracker.LIZLLL());
        c0ddk.appendParam("entrance_info", InflowFullProductTracker.LIZIZ((C339620DCz) aCallableS0S0700000_7.l0, InflowFullProductTracker.LIZLLL()));
        c0ddk.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c0ddk.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        c0ddk.appendParam(InflowFullProductTracker.LIZ(((C339620DCz) aCallableS0S0700000_7.l0).LIZIZ()));
        c0ddk.appendParam(InflowFullProductTracker.LJ());
        return c0ddk;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$3(ACallableS0S0700000_7 aCallableS0S0700000_7) {
        String eComEntranceForm;
        String promotionId;
        Integer promotionSource;
        String str;
        String productId;
        ProductLeaderBoardEntryStruct leaderBoardEntry;
        Integer rank;
        C0DDK c0ddk = new C0DDK();
        c0ddk.a = "product_flow_page";
        String str2 = "";
        if (((C0DE8) aCallableS0S0700000_7.l1).LJIJJLI) {
            eComEntranceForm = "guess_you_like";
        } else {
            ECLogExtraData logExtraData = ((AnchorV3Param) aCallableS0S0700000_7.l2).getLogExtraData();
            if (logExtraData == null || (eComEntranceForm = logExtraData.getEComEntranceForm()) == null) {
                eComEntranceForm = "";
            }
        }
        c0ddk.b = eComEntranceForm;
        c0ddk.c = String.valueOf(((C0DE8) aCallableS0S0700000_7.l1).LJIL);
        PromotionProductBaseStruct baseInfo = ((PromotionProductStruct) aCallableS0S0700000_7.l3).getBaseInfo();
        if (baseInfo == null || (promotionId = baseInfo.getPromotionId()) == null) {
            promotionId = "";
        }
        c0ddk.d = promotionId;
        PromotionProductBaseStruct baseInfo2 = ((PromotionProductStruct) aCallableS0S0700000_7.l3).getBaseInfo();
        String string = null;
        if (baseInfo2 != null) {
            promotionSource = baseInfo2.getPromotionSource();
        } else {
            promotionSource = null;
        }
        c0ddk.e = String.valueOf(promotionSource);
        c0ddk.f = (String) ((Ref.ObjectRef) aCallableS0S0700000_7.l4).element;
        if (!((C0DE8) aCallableS0S0700000_7.l1).LJIJJLI) {
            str = "";
        } else {
            str = "guess_you_like_product";
        }
        c0ddk.g = str;
        c0ddk.h = "product_card";
        PromotionProductAuthorEntriesStruct entryInfo = ((PromotionProductStruct) aCallableS0S0700000_7.l3).getEntryInfo();
        if (entryInfo != null && (leaderBoardEntry = entryInfo.getLeaderBoardEntry()) != null && (rank = leaderBoardEntry.getRank()) != null) {
            string = rank.toString();
        }
        c0ddk.i = string;
        c0ddk.j = (String) ((Ref.ObjectRef) aCallableS0S0700000_7.l5).element;
        c0ddk.k = (String) ((Ref.ObjectRef) aCallableS0S0700000_7.l6).element;
        PromotionProductBaseStruct baseInfo3 = ((PromotionProductStruct) aCallableS0S0700000_7.l3).getBaseInfo();
        if (baseInfo3 != null && (productId = baseInfo3.getProductId()) != null) {
            str2 = productId;
        }
        c0ddk.l = str2;
        InflowFullProductTracker.LIZ.getClass();
        c0ddk.appendParam(InflowFullProductTracker.LIZLLL());
        c0ddk.appendParam("entrance_info", InflowFullProductTracker.LIZIZ((C339620DCz) aCallableS0S0700000_7.l0, InflowFullProductTracker.LIZLLL()));
        c0ddk.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c0ddk.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        c0ddk.appendParam(InflowFullProductTracker.LIZ(((C339620DCz) aCallableS0S0700000_7.l0).LIZIZ()));
        c0ddk.appendParam(InflowFullProductTracker.LJ());
        return c0ddk;
    }

    public ACallableS0S0700000_7(C339620DCz c339620DCz, C0DE8 c0de8, AnchorV3Param anchorV3Param, PromotionProductStruct promotionProductStruct, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Ref.ObjectRef objectRef3, int i) {
        this.$t = i;
        this.l0 = c339620DCz;
        this.l1 = c0de8;
        this.l2 = anchorV3Param;
        this.l3 = promotionProductStruct;
        this.l4 = objectRef;
        this.l5 = objectRef2;
        this.l6 = objectRef3;
    }
}
