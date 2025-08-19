package Y;

import X.C0D93;
import X.C0DE8;
import X.C330200CqF;
import X.C339470DCk;
import X.C339580DCv;
import X.C339620DCz;
import X.InterfaceC330220CqH;
import android.content.Context;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.feed.fullproductinflow.event.InflowFullProductTracker;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.concurrent.Callable;

/* loaded from: classes53.dex */
public class ACallableS0S1310000_7 implements Callable {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;
    public boolean z4;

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

    public static final Object call$0(ACallableS0S1310000_7 aCallableS0S1310000_7) {
        PromotionProductStruct promotionInfo;
        Promotion promotionLJFF;
        C0DE8 c0de8 = (C0DE8) aCallableS0S1310000_7.l3;
        if (c0de8 != null && (promotionLJFF = c0de8.LJFF()) != null) {
            promotionInfo = promotionLJFF.getPromotionInfo();
        } else {
            promotionInfo = null;
        }
        C339580DCv c339580DCv = new C339580DCv();
        c339580DCv.a = C339470DCk.LIZIZ(promotionInfo) ? 1 : 0;
        c339580DCv.b = C339470DCk.LIZ(promotionInfo);
        c339580DCv.c = aCallableS0S1310000_7.z4 ? 1 : 0;
        C0DE8 c0de82 = (C0DE8) aCallableS0S1310000_7.l3;
        if (c0de82 != null && c0de82.LJIJJLI) {
            c339580DCv.d = "guess_you_like_product";
        }
        c339580DCv.appendParam("btm_id", aCallableS0S1310000_7.s0);
        Integer num = (Integer) aCallableS0S1310000_7.l1;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c339580DCv, (Context) aCallableS0S1310000_7.l2, null);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c339580DCv, (Context) aCallableS0S1310000_7.l2);
            }
        }
        c339580DCv.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c339580DCv.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c339580DCv;
    }

    public static final Object call$1(ACallableS0S1310000_7 aCallableS0S1310000_7) {
        C339580DCv c339580DCv = new C339580DCv();
        c339580DCv.a = C339470DCk.LIZIZ((PromotionProductStruct) aCallableS0S1310000_7.l2) ? 1 : 0;
        c339580DCv.b = C339470DCk.LIZ((PromotionProductStruct) aCallableS0S1310000_7.l2);
        c339580DCv.c = aCallableS0S1310000_7.z4 ? 1 : 0;
        if (((C0DE8) aCallableS0S1310000_7.l3).LJIJJLI) {
            c339580DCv.d = "guess_you_like_product";
        }
        c339580DCv.appendParam("btm_id", aCallableS0S1310000_7.s0);
        InflowFullProductTracker.LIZ.getClass();
        c339580DCv.appendParam(InflowFullProductTracker.LIZLLL());
        c339580DCv.appendParam("entrance_info", InflowFullProductTracker.LIZIZ((C339620DCz) aCallableS0S1310000_7.l1, InflowFullProductTracker.LIZLLL()));
        c339580DCv.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c339580DCv.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        c339580DCv.appendParam(InflowFullProductTracker.LIZ(((C339620DCz) aCallableS0S1310000_7.l1).LIZIZ()));
        c339580DCv.appendParam(InflowFullProductTracker.LJ());
        return c339580DCv;
    }

    public static final Object call$2(ACallableS0S1310000_7 aCallableS0S1310000_7) {
        C339580DCv c339580DCv = new C339580DCv();
        c339580DCv.a = C339470DCk.LIZIZ((PromotionProductStruct) aCallableS0S1310000_7.l2) ? 1 : 0;
        c339580DCv.b = C339470DCk.LIZ((PromotionProductStruct) aCallableS0S1310000_7.l2);
        c339580DCv.c = aCallableS0S1310000_7.z4 ? 1 : 0;
        if (((C0DE8) aCallableS0S1310000_7.l3).LJIJJLI) {
            c339580DCv.d = "guess_you_like_product";
        }
        c339580DCv.appendParam("btm_id", aCallableS0S1310000_7.s0);
        InflowFullProductTracker.LIZ.getClass();
        c339580DCv.appendParam(InflowFullProductTracker.LIZLLL());
        c339580DCv.appendParam("entrance_info", InflowFullProductTracker.LIZIZ((C339620DCz) aCallableS0S1310000_7.l1, InflowFullProductTracker.LIZLLL()));
        c339580DCv.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c339580DCv.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        c339580DCv.appendParam(InflowFullProductTracker.LIZ(((C339620DCz) aCallableS0S1310000_7.l1).LIZIZ()));
        c339580DCv.appendParam(InflowFullProductTracker.LJ());
        return c339580DCv;
    }

    public ACallableS0S1310000_7(Object obj, Object obj2, Object obj3, boolean z, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.l3 = obj3;
        this.z4 = z;
        this.s0 = str;
    }
}
