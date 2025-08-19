package Y;

import X.C0RZX;
import X.C2268221DjV;
import X.C703670RcA;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoPublishActivity;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.vesdk.runtime.VEMem;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public class AObjectS25S0000000_16 implements Function0 {
    public final int $t;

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
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            default:
                return null;
        }
    }

    public static final Object invoke$11(AObjectS25S0000000_16 aObjectS25S0000000_16) {
        return Unit.INSTANCE;
    }

    public static final Object invoke$12(AObjectS25S0000000_16 aObjectS25S0000000_16) {
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS25S0000000_16 aObjectS25S0000000_16) {
        return Boolean.FALSE;
    }

    public static final Object invoke$5(AObjectS25S0000000_16 aObjectS25S0000000_16) {
        return C703670RcA.O4;
    }

    public static final Object invoke$6(AObjectS25S0000000_16 aObjectS25S0000000_16) {
        return Boolean.FALSE;
    }

    public static final Object invoke$8(AObjectS25S0000000_16 aObjectS25S0000000_16) {
        return Boolean.TRUE;
    }

    public AObjectS25S0000000_16(int i) {
        this.$t = i;
    }

    public static final Object invoke$0(AObjectS25S0000000_16 aObjectS25S0000000_16) {
        throw new IllegalArgumentException("MvImageChooseAdapter#setData mediaTotal.get(mediaIndex) == null，只在debug 抛出。请联系@zhoubo.deskid");
    }

    public static final Object invoke$1(AObjectS25S0000000_16 aObjectS25S0000000_16) {
        CreativeMonitorExperiment.LJII("tool_camerakit_shot_screen_error", new AObjectS110S0000000_16(7));
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS25S0000000_16 aObjectS25S0000000_16) {
        return Boolean.valueOf(VEMem.getInstance().inLowMemMode());
    }

    public static final Object invoke$7(AObjectS25S0000000_16 aObjectS25S0000000_16) {
        CreativeMonitorExperiment.LJII("tool_camerakit_shot_screen_error", new AObjectS110S0000000_16(12));
        return Unit.INSTANCE;
    }

    public static final Object invoke$9(AObjectS25S0000000_16 aObjectS25S0000000_16) {
        return Boolean.valueOf(VEMem.getInstance().inLowMemMode());
    }

    public static final Object invoke$10(AObjectS25S0000000_16 aObjectS25S0000000_16) {
        int i = VideoPublishActivity.f12579t;
        PerfStepMonitor.LIZ.path("creative_tools_pref_path_publish_first_frame", new AObjectS110S0000000_16(21));
        return null;
    }

    public static final Object invoke$13(AObjectS25S0000000_16 aObjectS25S0000000_16) {
        return C2268221DjV.LIZ().LJJZZI().LJ().create();
    }

    public static final Object invoke$3(AObjectS25S0000000_16 aObjectS25S0000000_16) {
        boolean z;
        if (C0RZX.LIZ) {
            return Boolean.FALSE;
        }
        if (ActivityStack.isAppBackGround() && ActivityStack.getStartedActivitys().length <= 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
