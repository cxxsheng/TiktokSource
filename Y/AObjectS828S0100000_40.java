package Y;

import X.C20279914Gs;
import android.view.View;
import com.bytedance.android.shopping.infeed.weights.InFeedProductHeaderView;
import com.bytedance.android.shopping.inflow.cardui.product.header.indicator.ProductCardProgressIndicator;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes36.dex */
public class AObjectS828S0100000_40 implements Function3 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    public AObjectS828S0100000_40(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$1(AObjectS828S0100000_40 aObjectS828S0100000_40, Object obj, Object obj2, Object obj3) {
        ((C20279914Gs) aObjectS828S0100000_40.l0).getClass();
        C20279914Gs.LJIJ(((Integer) obj2).intValue(), (View) obj, null, null, ((Integer) obj3).intValue(), 0);
        return null;
    }

    public static final Object invoke$0(AObjectS828S0100000_40 aObjectS828S0100000_40, Object obj, Object obj2, Object obj3) {
        long jLongValue = ((Number) obj).longValue();
        long jLongValue2 = ((Number) obj2).longValue();
        long jLongValue3 = ((Number) obj3).longValue();
        if (jLongValue != -1 && jLongValue2 != -1) {
            float f = (jLongValue3 - jLongValue) / (jLongValue2 - jLongValue);
            try {
                ProductCardProgressIndicator videoProgress = ((InFeedProductHeaderView) aObjectS828S0100000_40.l0).getVideoProgress();
                if (videoProgress != null) {
                    videoProgress.LIZJ(f);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.inf8.wei.InFeedProductHeaderView$videoPlayProgressUpdateListener$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return Unit.INSTANCE;
    }
}
