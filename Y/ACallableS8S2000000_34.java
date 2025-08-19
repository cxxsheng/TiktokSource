package Y;

import X.C1741480vJH;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.business.chat.root.strategy.StrategyConfigManager;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes29.dex */
public class ACallableS8S2000000_34 implements Callable {
    public final int $t;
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

    public static final Object call$0(ACallableS8S2000000_34 aCallableS8S2000000_34) {
        StrategyConfigManager strategyConfigManager = StrategyConfigManager.a;
        StrategyConfigManager.LJJ(aCallableS8S2000000_34.s0, aCallableS8S2000000_34.s1, null, null);
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS8S2000000_34 aCallableS8S2000000_34) {
        EmojiServiceProxy.get().LJIILLIIL();
        return C1741480vJH.LIZ.LJIIIZ(aCallableS8S2000000_34.s0, aCallableS8S2000000_34.s1);
    }

    public ACallableS8S2000000_34(String str, String str2, int i) {
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
    }
}
