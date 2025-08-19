package Y;

import X.C271440Adf;
import com.bytedance.android.live.base.model.Appointment__ProtoDecoder;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import kotlin.jvm.functions.Function0;

/* loaded from: classes16.dex */
public class AObjectS30S0000000_22 implements Function0 {
    public final int $t;

    public static final Object invoke$1(AObjectS30S0000000_22 aObjectS30S0000000_22) {
        return Appointment__ProtoDecoder.meta_live_fragments_map$_anonymous_();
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
            default:
                return null;
        }
    }

    public static final Object invoke$4(AObjectS30S0000000_22 aObjectS30S0000000_22) {
        return Boolean.TRUE;
    }

    public static final Object invoke$5(AObjectS30S0000000_22 aObjectS30S0000000_22) {
        return Boolean.FALSE;
    }

    public AObjectS30S0000000_22(int i) {
        this.$t = i;
    }

    public static final Object invoke$0(AObjectS30S0000000_22 aObjectS30S0000000_22) {
        return ServiceManager.getService(IPerformanceManager.class);
    }

    public static final Object invoke$2(AObjectS30S0000000_22 aObjectS30S0000000_22) {
        int i = C271440Adf.J5;
        return Boolean.TRUE;
    }

    public static final Object invoke$3(AObjectS30S0000000_22 aObjectS30S0000000_22) {
        int i = C271440Adf.J5;
        return Boolean.FALSE;
    }
}
