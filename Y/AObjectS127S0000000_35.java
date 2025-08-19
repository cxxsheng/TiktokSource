package Y;

import com.ss.android.vesdk.VEDisplaySettings;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes30.dex */
public class AObjectS127S0000000_35 implements Function1 {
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

    public AObjectS127S0000000_35(int i) {
        this.$t = i;
    }

    public static final Object invoke$1(AObjectS127S0000000_35 aObjectS127S0000000_35, Object obj) {
        ((VEDisplaySettings.Builder) obj).setFitMode(VEDisplaySettings.VEDisplayFitMode.SCALE_MODE_CENTER_CROP);
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS127S0000000_35 aObjectS127S0000000_35, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(2, new AObjectS41S0000000_35(5));
        return callScope.onDefault(new AObjectS41S0000000_35(6));
    }

    public static final Object invoke$3(AObjectS127S0000000_35 aObjectS127S0000000_35, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(2, new AObjectS41S0000000_35(7));
        return callScope.onDefault(new AObjectS13S0000000_3(0));
    }

    public static final Object invoke$0(AObjectS127S0000000_35 aObjectS127S0000000_35, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(4, new AObjectS41S0000000_35(1));
        callScope.on(6, new AObjectS41S0000000_35(2));
        return callScope.onDefault(new AObjectS41S0000000_35(3));
    }
}
