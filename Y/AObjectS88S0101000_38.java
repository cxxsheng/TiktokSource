package Y;

import X.C194971119q;
import android.content.Context;
import android.content.Intent;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.experiment.ProfileUrgeLiveExperiment;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes33.dex */
public class AObjectS88S0101000_38 implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS88S0101000_38 aObjectS88S0101000_38) {
        Context context = (Context) aObjectS88S0101000_38.l0;
        int i = aObjectS88S0101000_38.i1;
        Intent intent = new Intent(context, (Class<?>) AwemePaasTargetUtilsKt.call(new C194971119q(i)));
        intent.putExtra("from_where", i);
        return intent;
    }

    public static final Object invoke$1(AObjectS88S0101000_38 aObjectS88S0101000_38) {
        String str;
        int i = aObjectS88S0101000_38.i1;
        Context context = (Context) aObjectS88S0101000_38.l0;
        if (i == 21) {
            if (ProfileUrgeLiveExperiment.LIZ()) {
                str = "//notification_urge_v2";
            } else {
                str = "//notification_urge";
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, str);
            smartRouteBuildRoute.withParam("from_where", i);
            return smartRouteBuildRoute.buildIntent();
        }
        Intent intent = new Intent(context, (Class<?>) AwemePaasTargetUtilsKt.call(new C194971119q(i)));
        intent.putExtra("from_where", i);
        return intent;
    }

    public AObjectS88S0101000_38(int i, Object obj, int i2) {
        this.$t = i2;
        this.i1 = i;
        this.l0 = obj;
    }
}
