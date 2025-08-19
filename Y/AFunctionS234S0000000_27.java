package Y;

import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.video.simcommon.PreloaderInitImpl;
import io.reactivex.functions.Function;

/* loaded from: classes21.dex */
public class AFunctionS234S0000000_27 implements Function {
    public final int $t;

    public static final Object apply$1(AFunctionS234S0000000_27 aFunctionS234S0000000_27, Object obj) {
        return PreloaderInitImpl.lambda$afterInitAsync$0((Activity) obj);
    }

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        switch (this.$t) {
            case 0:
                return apply$0(this, obj);
            case 1:
                return apply$1(this, obj);
            default:
                return null;
        }
    }

    public AFunctionS234S0000000_27(int i) {
        this.$t = i;
    }

    public static final Object apply$0(AFunctionS234S0000000_27 aFunctionS234S0000000_27, Object obj) {
        return Boolean.valueOf(AppMonitor.INSTANCE.isAppBackground());
    }
}
