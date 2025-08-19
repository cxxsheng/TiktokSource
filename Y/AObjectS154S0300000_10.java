package Y;

import android.app.Activity;
import com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public class AObjectS154S0300000_10 implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    public static final Object invoke$0(AObjectS154S0300000_10 aObjectS154S0300000_10) {
        return ((PushService) aObjectS154S0300000_10.l0).lambda$requestPushPermissionV2$0((Activity) aObjectS154S0300000_10.l1, (IPushPermissionRequestCallback) aObjectS154S0300000_10.l2);
    }

    public static final Object invoke$1(AObjectS154S0300000_10 aObjectS154S0300000_10) {
        return ((PushService) aObjectS154S0300000_10.l0).lambda$requestPushPermissionV2$1((Activity) aObjectS154S0300000_10.l1, (IPushPermissionRequestCallback) aObjectS154S0300000_10.l2);
    }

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

    public AObjectS154S0300000_10(PushService pushService, Activity activity, IPushPermissionRequestCallback iPushPermissionRequestCallback, int i) {
        this.$t = i;
        this.l0 = pushService;
        this.l1 = activity;
        this.l2 = iPushPermissionRequestCallback;
    }
}
