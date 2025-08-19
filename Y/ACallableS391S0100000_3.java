package Y;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.ugc.live.sdk.message.data.IMessage;
import java.util.concurrent.Callable;

/* loaded from: classes34.dex */
public class ACallableS391S0100000_3 implements Callable {
    public final int $t;
    public Object l0;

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

    public static final Object call$0(ACallableS391S0100000_3 aCallableS391S0100000_3) {
        return GsonProtectorUtils.toJson(GsonHelper.get(), (IMessage) aCallableS391S0100000_3.l0);
    }

    public static final Object call$1(ACallableS391S0100000_3 aCallableS391S0100000_3) {
        return GsonProtectorUtils.toJson(GsonHelper.get(), (IMessage) aCallableS391S0100000_3.l0);
    }

    public ACallableS391S0100000_3(IMessage iMessage, int i) {
        this.$t = i;
        this.l0 = iMessage;
    }
}
