package Y;

import X.C0HQ2;
import X.C1FEY;
import X.C2268221DjV;
import android.app.Application;
import com.bytedance.common.jato.views.LayoutHookHelper;
import com.bytedance.common.jato.views.ViewOpt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.FixSizeMeasureOpt;
import java.util.concurrent.Callable;

/* loaded from: classes42.dex */
public class ACallableS227S0000000_46 implements Callable {
    public final int $t;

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

    public ACallableS227S0000000_46(int i) {
        this.$t = i;
    }

    public static final Object call$0(ACallableS227S0000000_46 aCallableS227S0000000_46) throws Throwable {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        String str = C1FEY.LJIILL;
        C0HQ2.LIZJ(R.raw.fake3d, applicationLIZIZ, str);
        C0HQ2.LIZJ(R.raw.soul_scale, applicationLIZIZ, str);
        return null;
    }

    public static final Object call$1(ACallableS227S0000000_46 aCallableS227S0000000_46) {
        if (FixSizeMeasureOpt.LIZ() && !FixSizeMeasureOpt.LIZIZ) {
            ViewOpt.setIsDebug(false);
            new LayoutHookHelper("preload", null);
            FixSizeMeasureOpt.LIZIZ = true;
        }
        return null;
    }
}
