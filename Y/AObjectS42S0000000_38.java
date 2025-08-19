package Y;

import X.C19317810b7;
import X.C342001Eh;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.experiment.AppLogPullSettingsDelay;
import kotlin.jvm.functions.Function0;

/* loaded from: classes33.dex */
public class AObjectS42S0000000_38 implements Function0 {
    public final int $t;

    public static final Object invoke$10(AObjectS42S0000000_38 aObjectS42S0000000_38) {
        return "item";
    }

    public static final Object invoke$5(AObjectS42S0000000_38 aObjectS42S0000000_38) {
        int i = C19317810b7.f3942m;
        return null;
    }

    public static final Object invoke$9(AObjectS42S0000000_38 aObjectS42S0000000_38) {
        return "publish_push";
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS42S0000000_38 aObjectS42S0000000_38) {
        return Boolean.TRUE;
    }

    public static final Object invoke$1(AObjectS42S0000000_38 aObjectS42S0000000_38) {
        return Boolean.FALSE;
    }

    public static final Object invoke$2(AObjectS42S0000000_38 aObjectS42S0000000_38) {
        return Boolean.TRUE;
    }

    public static final Object invoke$3(AObjectS42S0000000_38 aObjectS42S0000000_38) {
        return Boolean.TRUE;
    }

    public static final Object invoke$4(AObjectS42S0000000_38 aObjectS42S0000000_38) {
        return Boolean.FALSE;
    }

    public static final Object invoke$8(AObjectS42S0000000_38 aObjectS42S0000000_38) {
        return Boolean.FALSE;
    }

    public AObjectS42S0000000_38(int i) {
        this.$t = i;
    }

    public static final Object invoke$6(AObjectS42S0000000_38 aObjectS42S0000000_38) {
        Keva keva = AppLogPullSettingsDelay.b;
        boolean z = false;
        boolean z2 = true;
        if (!keva.getBoolean("settings_pulled", false)) {
            if (System.currentTimeMillis() - keva.getLong("settings_pulled_time", 0L) < ((Number) C342001Eh.LIZ.getValue()).longValue()) {
                z = true;
            }
            z2 = z;
        }
        return Boolean.valueOf(z2);
    }

    public static final Object invoke$7(AObjectS42S0000000_38 aObjectS42S0000000_38) {
        Keva keva = AppLogPullSettingsDelay.b;
        boolean z = false;
        boolean z2 = true;
        if (!keva.getBoolean("sampling_pulled", false)) {
            if (System.currentTimeMillis() - keva.getLong("sampling_pulled_time", 0L) < ((Number) C342001Eh.LIZ.getValue()).longValue()) {
                z = true;
            }
            z2 = z;
        }
        return Boolean.valueOf(z2);
    }
}
