package Y;

import X.C0D93;
import X.C0D9W;
import X.C0DE8;
import X.C0DLJ;
import X.C330200CqF;
import X.C338330D8a;
import X.C341340DJp;
import X.C341910DLu;
import X.InterfaceC330220CqH;
import android.content.Context;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.api.anchorv3.ECLogExtraData;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.concurrent.Callable;
import kotlin.ULong;

/* loaded from: classes53.dex */
public class ACallableS0S2300000_7 implements Callable {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;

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

    public static final Object call$0(ACallableS0S2300000_7 aCallableS0S2300000_7) {
        String enterFrom;
        ProductFeedViewModel productFeedViewModel;
        AnchorV3Param anchorV3ParamAl1;
        ECLogExtraData logExtraData;
        C0DLJ c0dlj = new C0DLJ() { // from class: X.0DLK
        };
        C0DE8 c0de8 = (C0DE8) aCallableS0S2300000_7.l4;
        if (c0de8 != null && (productFeedViewModel = c0de8.LJIJ) != null && (anchorV3ParamAl1 = productFeedViewModel.al1()) != null && (logExtraData = anchorV3ParamAl1.getLogExtraData()) != null) {
            enterFrom = logExtraData.getEnterFrom();
        } else {
            enterFrom = null;
        }
        c0dlj.a = enterFrom;
        c0dlj.c = aCallableS0S2300000_7.s0;
        c0dlj.b = aCallableS0S2300000_7.s1;
        Integer num = (Integer) aCallableS0S2300000_7.l2;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c0dlj, (Context) aCallableS0S2300000_7.l3, null);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c0dlj, (Context) aCallableS0S2300000_7.l3);
            }
        }
        c0dlj.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c0dlj.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c0dlj;
    }

    public static final Object call$1(ACallableS0S2300000_7 aCallableS0S2300000_7) {
        String enterFrom;
        ProductFeedViewModel productFeedViewModel;
        AnchorV3Param anchorV3ParamAl1;
        ECLogExtraData logExtraData;
        C0DLJ c0dlj = new C0DLJ() { // from class: X.0DLL
        };
        C0DE8 c0de8 = (C0DE8) aCallableS0S2300000_7.l4;
        if (c0de8 != null && (productFeedViewModel = c0de8.LJIJ) != null && (anchorV3ParamAl1 = productFeedViewModel.al1()) != null && (logExtraData = anchorV3ParamAl1.getLogExtraData()) != null) {
            enterFrom = logExtraData.getEnterFrom();
        } else {
            enterFrom = null;
        }
        c0dlj.a = enterFrom;
        c0dlj.c = aCallableS0S2300000_7.s0;
        c0dlj.b = aCallableS0S2300000_7.s1;
        Integer num = (Integer) aCallableS0S2300000_7.l2;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c0dlj, (Context) aCallableS0S2300000_7.l3, null);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c0dlj, (Context) aCallableS0S2300000_7.l3);
            }
        }
        c0dlj.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c0dlj.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c0dlj;
    }

    public static final Object call$2(ACallableS0S2300000_7 aCallableS0S2300000_7) {
        C338330D8a c338330D8a = new C338330D8a(aCallableS0S2300000_7.s0);
        c338330D8a.a = C0D9W.LIZLLL((PromotionProductStruct) aCallableS0S2300000_7.l4);
        c338330D8a.b = aCallableS0S2300000_7.s1;
        Integer num = (Integer) aCallableS0S2300000_7.l2;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c338330D8a, (Context) aCallableS0S2300000_7.l3, null);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c338330D8a, (Context) aCallableS0S2300000_7.l3);
            }
        }
        c338330D8a.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c338330D8a.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c338330D8a;
    }

    public static final Object call$3(ACallableS0S2300000_7 aCallableS0S2300000_7) {
        C341910DLu c341910DLu = new C341910DLu("inflow_redpacket_click");
        c341910DLu.a = aCallableS0S2300000_7.s0;
        c341910DLu.b = aCallableS0S2300000_7.s1;
        c341910DLu.c = ULong.m2086toStringimpl(((ULong) aCallableS0S2300000_7.l4).m2092unboximpl());
        Integer num = (Integer) aCallableS0S2300000_7.l2;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c341910DLu, (Context) aCallableS0S2300000_7.l3, null);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c341910DLu, (Context) aCallableS0S2300000_7.l3);
            }
        }
        c341910DLu.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c341910DLu.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c341910DLu;
    }

    public static final Object call$4(ACallableS0S2300000_7 aCallableS0S2300000_7) {
        C341910DLu c341910DLu = new C341910DLu("inflow_redpacket_show");
        c341910DLu.a = aCallableS0S2300000_7.s0;
        c341910DLu.b = aCallableS0S2300000_7.s1;
        c341910DLu.c = ULong.m2086toStringimpl(((ULong) aCallableS0S2300000_7.l4).m2092unboximpl());
        Integer num = (Integer) aCallableS0S2300000_7.l2;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c341910DLu, (Context) aCallableS0S2300000_7.l3, null);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c341910DLu, (Context) aCallableS0S2300000_7.l3);
            }
        }
        c341910DLu.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c341910DLu.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c341910DLu;
    }

    public static final Object call$5(ACallableS0S2300000_7 aCallableS0S2300000_7) {
        String enterFrom;
        ProductFeedViewModel productFeedViewModel;
        AnchorV3Param anchorV3ParamAl1;
        ECLogExtraData logExtraData;
        C341340DJp c341340DJp = new C341340DJp();
        c341340DJp.a = aCallableS0S2300000_7.s0;
        C0DE8 c0de8 = (C0DE8) aCallableS0S2300000_7.l4;
        if (c0de8 != null && (productFeedViewModel = c0de8.LJIJ) != null && (anchorV3ParamAl1 = productFeedViewModel.al1()) != null && (logExtraData = anchorV3ParamAl1.getLogExtraData()) != null) {
            enterFrom = logExtraData.getEnterFrom();
        } else {
            enterFrom = null;
        }
        c341340DJp.c = enterFrom;
        c341340DJp.b = aCallableS0S2300000_7.s1;
        Integer num = (Integer) aCallableS0S2300000_7.l2;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c341340DJp, (Context) aCallableS0S2300000_7.l3, null);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c341340DJp, (Context) aCallableS0S2300000_7.l3);
            }
        }
        c341340DJp.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c341340DJp.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c341340DJp;
    }

    public ACallableS0S2300000_7(Object obj, Object obj2, String str, Object obj3, String str2, int i) {
        this.$t = i;
        this.l2 = obj;
        this.l3 = obj2;
        this.s0 = str;
        this.l4 = obj3;
        this.s1 = str2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACallableS0S2300000_7(android.content.Context r2, X.C0DE8 r3, java.lang.Integer r4, java.lang.String r5, java.lang.String r6, int r7) {
        /*
            r1 = this;
            r1.$t = r7
            switch(r7) {
                case 0: goto L14;
                case 1: goto L14;
                default: goto L5;
            }
        L5:
            r0 = r1
            r0.l2 = r4
            r0.l3 = r2
            r0.s0 = r5
            r0.l4 = r3
            r0.s1 = r6
        L10:
            r0.<init>()
            return
        L14:
            r0 = r1
            r0.l2 = r4
            r0.l3 = r2
            r0.l4 = r3
            r0.s0 = r5
            r0.s1 = r6
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS0S2300000_7.<init>(android.content.Context, X.0DE8, java.lang.Integer, java.lang.String, java.lang.String, int):void");
    }
}
