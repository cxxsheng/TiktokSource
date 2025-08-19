package Y;

import X.C411060FxN;
import com.ss.android.ugc.aweme.commercialize.coupon.api.CouponApi;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public class ACallableS0S1001000_9 implements Callable {
    public final int $t;
    public int i1;
    public String s0;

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

    public static final Object call$0(ACallableS0S1001000_9 aCallableS0S1001000_9) {
        return C411060FxN.LIZIZ.setPushSettingItem(aCallableS0S1001000_9.s0, aCallableS0S1001000_9.i1);
    }

    public static final Object call$1(ACallableS0S1001000_9 aCallableS0S1001000_9) {
        return CouponApi.LIZ(aCallableS0S1001000_9.i1, aCallableS0S1001000_9.s0);
    }

    public ACallableS0S1001000_9(int i, String str, int i2) {
        this.$t = i2;
        this.i1 = i;
        this.s0 = str;
    }
}
