package Y;

import com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity;
import com.ss.android.ugc.aweme.shortvideo.vechoosecover.ChooseCoverActivity;
import com.ss.android.ugc.tools.performance.ALSComponentMonitor;
import kotlin.jvm.functions.Function0;

/* loaded from: classes10.dex */
public class AObjectS26S0000000_17 implements Function0 {
    public final int $t;

    public static final Object invoke$4(AObjectS26S0000000_17 aObjectS26S0000000_17) {
        return null;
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
            default:
                return null;
        }
    }

    public static final Object invoke$6(AObjectS26S0000000_17 aObjectS26S0000000_17) {
        return Boolean.TRUE;
    }

    public static final Object invoke$7(AObjectS26S0000000_17 aObjectS26S0000000_17) {
        return Boolean.TRUE;
    }

    public AObjectS26S0000000_17(int i) {
        this.$t = i;
    }

    public static final Object invoke$2(AObjectS26S0000000_17 aObjectS26S0000000_17) {
        return 0L;
    }

    public static final Object invoke$3(AObjectS26S0000000_17 aObjectS26S0000000_17) {
        throw new IllegalStateException("VideoPublishEditModel preview invalid!!");
    }

    public static final Object invoke$0(AObjectS26S0000000_17 aObjectS26S0000000_17) {
        boolean z = VEVideoPublishEditActivity.P0;
        throw new IllegalStateException("VideoPublishEditModel preview invalid!!");
    }

    public static final Object invoke$1(AObjectS26S0000000_17 aObjectS26S0000000_17) {
        boolean z = VEVideoPublishEditActivity.P0;
        ALSComponentMonitor.LIZ("edit");
        return null;
    }

    public static final Object invoke$5(AObjectS26S0000000_17 aObjectS26S0000000_17) {
        int i = ChooseCoverActivity.i;
        throw new IllegalArgumentException("ChooseCoverActivity onCreate error, model == null");
    }
}
