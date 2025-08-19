package Y;

import com.bytedance.ies.ugc.aweme.commercialize.splash.init.SplashAdDataManagerSelector;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.main.MainActivity;
import com.ss.android.ugc.aweme.sandbox.net.DevelopModeApi;
import java.util.concurrent.Callable;

/* loaded from: classes40.dex */
public class ACallableS226S0000000_44 implements Callable {
    public final int $t;

    public static final Object call$1(ACallableS226S0000000_44 aCallableS226S0000000_44) {
        return MainActivity.lambda$onCreate$6();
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
            default:
                return null;
        }
    }

    public ACallableS226S0000000_44(int i) {
        this.$t = i;
    }

    public static final Object call$0(ACallableS226S0000000_44 aCallableS226S0000000_44) {
        SplashAdLogger.PICK.d("SplashSDKManager", "delOutDataSplashAwemeAd");
        SplashAdDataManagerSelector.LIZ.LJI();
        return null;
    }

    public static final Object call$2(ACallableS226S0000000_44 aCallableS226S0000000_44) {
        ALog.d("DevelopManager", "do request develop app list");
        return DevelopModeApi.LIZJ();
    }
}
