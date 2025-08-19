package Y;

import X.C1740710vI2;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes45.dex */
public class ACallableS7S0010000_4 implements Callable {
    public final int $t;
    public boolean z0;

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

    public static final Object call$0(ACallableS7S0010000_4 aCallableS7S0010000_4) {
        if (aCallableS7S0010000_4.z0) {
            UIUtils.displayToast(C1740710vI2.LIZJ(), R.string.__res_0x7f1152ce);
        } else {
            UIUtils.displayToast(C1740710vI2.LIZJ(), R.string.__res_0x7f1148ba);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS7S0010000_4 aCallableS7S0010000_4) {
        int i;
        if (aCallableS7S0010000_4.z0) {
            i = R.string.__res_0x7f1148bd;
        } else {
            i = R.string.__res_0x7f1148ba;
        }
        UIUtils.displayToast(C1740710vI2.LIZJ(), i);
        return Unit.INSTANCE;
    }

    public ACallableS7S0010000_4(boolean z, int i) {
        this.$t = i;
        this.z0 = z;
    }
}
