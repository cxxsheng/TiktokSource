package Y;

import X.C13Q3;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.aweme.miniapp_impl.address.AddressApi;
import java.util.concurrent.Callable;

/* loaded from: classes36.dex */
public class ACallableS225S0000000_40 implements Callable {
    public final int $t;

    public static final Object call$1(ACallableS225S0000000_40 aCallableS225S0000000_40) {
        return null;
    }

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

    public ACallableS225S0000000_40(int i) {
        this.$t = i;
    }

    public static final Object call$2(ACallableS225S0000000_40 aCallableS225S0000000_40) {
        return AddressApi.LIZ();
    }

    public static final Object call$3(ACallableS225S0000000_40 aCallableS225S0000000_40) {
        return AddressApi.LIZ();
    }

    public static final Object call$0(ACallableS225S0000000_40 aCallableS225S0000000_40) {
        TTNetInit.tryStartTTNetDetect(C13Q3.LJIILLIIL, 10, 26);
        return null;
    }
}
