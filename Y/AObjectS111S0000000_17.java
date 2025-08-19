package Y;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class AObjectS111S0000000_17 implements Function1 {
    public final int $t;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public AObjectS111S0000000_17(int i) {
        this.$t = i;
    }

    public static final Object invoke$1(AObjectS111S0000000_17 aObjectS111S0000000_17, Object obj) {
        boolean z = VEVideoPublishEditActivity.P0;
        ((IPerfStepMonitor.IBuilder) obj).step("activity_on_start", null);
        return null;
    }

    public static final Object invoke$2(AObjectS111S0000000_17 aObjectS111S0000000_17, Object obj) {
        boolean z = VEVideoPublishEditActivity.P0;
        ((IPerfStepMonitor.IBuilder) obj).step("activity_on_resume", null);
        return null;
    }

    public static final Object invoke$3(AObjectS111S0000000_17 aObjectS111S0000000_17, Object obj) {
        boolean z = VEVideoPublishEditActivity.P0;
        ((EventMapBuilder) obj).appendParam("login", "false");
        return null;
    }

    public static final Object invoke$0(AObjectS111S0000000_17 aObjectS111S0000000_17, Object obj) {
        boolean z;
        if (obj instanceof Number) {
            if (((Number) obj).intValue() != 0) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = Boolean.parseBoolean(String.valueOf(obj));
        }
        return Boolean.valueOf(z);
    }
}
