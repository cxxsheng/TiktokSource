package Y;

import X.C0D93;
import X.C0DTS;
import X.C330200CqF;
import X.InterfaceC330220CqH;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.concurrent.Callable;

/* loaded from: classes53.dex */
public class ACallableS0S1221000_7 implements Callable {
    public final int $t;
    public int i5;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;
    public boolean z4;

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

    public static final Object call$0(ACallableS0S1221000_7 aCallableS0S1221000_7) {
        String str;
        String str2;
        String str3;
        C0DTS c0dts = new C0DTS("save_money_card_module_click");
        if (aCallableS0S1221000_7.z3) {
            str = "video_product_feeds_new_resource";
        } else {
            str = "video_product_feeds_discount_area";
        }
        c0dts.a = str;
        c0dts.b = aCallableS0S1221000_7.s0;
        if (aCallableS0S1221000_7.i5 == 2) {
            str2 = "use";
        } else {
            str2 = "sale";
        }
        c0dts.c = str2;
        if (aCallableS0S1221000_7.z4) {
            str3 = "first_card_product";
        } else {
            str3 = "guess_you_like_product";
        }
        c0dts.d = str3;
        Integer num = (Integer) aCallableS0S1221000_7.l1;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c0dts, (Context) aCallableS0S1221000_7.l2, null);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c0dts, (Context) aCallableS0S1221000_7.l2);
            }
        }
        c0dts.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c0dts.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c0dts;
    }

    public static final Object call$1(ACallableS0S1221000_7 aCallableS0S1221000_7) {
        String str;
        String str2;
        String str3;
        C0DTS c0dts = new C0DTS("save_money_card_module_show");
        if (aCallableS0S1221000_7.z3) {
            str = "video_product_feeds_new_resource";
        } else {
            str = "video_product_feeds_discount_area";
        }
        c0dts.a = str;
        c0dts.b = aCallableS0S1221000_7.s0;
        if (aCallableS0S1221000_7.i5 == 2) {
            str2 = "use";
        } else {
            str2 = "sale";
        }
        c0dts.c = str2;
        if (aCallableS0S1221000_7.z4) {
            str3 = "first_card_product";
        } else {
            str3 = "guess_you_like_product";
        }
        c0dts.d = str3;
        Integer num = (Integer) aCallableS0S1221000_7.l1;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c0dts, (Context) aCallableS0S1221000_7.l2, null);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c0dts, (Context) aCallableS0S1221000_7.l2);
            }
        }
        c0dts.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c0dts.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c0dts;
    }

    public ACallableS0S1221000_7(Integer num, Context context, boolean z, String str, int i, boolean z2, int i2) {
        this.$t = i2;
        this.l1 = num;
        this.l2 = context;
        this.z3 = z;
        this.s0 = str;
        this.i5 = i;
        this.z4 = z2;
    }
}
