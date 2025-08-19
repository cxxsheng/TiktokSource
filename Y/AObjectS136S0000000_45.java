package Y;

import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes41.dex */
public class AObjectS136S0000000_45 implements Function1 {
    public final int $t;

    public static final Object invoke$0(AObjectS136S0000000_45 aObjectS136S0000000_45, Object obj) {
        return Boolean.valueOf(DeviceidManager.getDiviceIdChangedOb$lambda$6((String) obj));
    }

    public static final Object invoke$1(AObjectS136S0000000_45 aObjectS136S0000000_45, Object obj) {
        return Boolean.valueOf(DeviceidManager.getValidDeviceIdAsync$lambda$0((String) obj));
    }

    public static final Object invoke$2(AObjectS136S0000000_45 aObjectS136S0000000_45, Object obj) {
        return Boolean.valueOf(DeviceidManager.getValidInstallIdAsync$lambda$2((String) obj));
    }

    public static final Object invoke$3(AObjectS136S0000000_45 aObjectS136S0000000_45, Object obj) {
        return Boolean.valueOf(DeviceidManager.getInstallIdChangedOb$lambda$4((String) obj));
    }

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
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    public AObjectS136S0000000_45(int i) {
        this.$t = i;
    }

    public static final Object invoke$5(AObjectS136S0000000_45 aObjectS136S0000000_45, Object obj) {
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS136S0000000_45 aObjectS136S0000000_45, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(3, new ARunnableS167S0000000_45(5));
        return callScope.onDefault(new ARunnableS167S0000000_45(6));
    }

    public static final Object invoke$6(AObjectS136S0000000_45 aObjectS136S0000000_45, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(2, new AObjectS48S0000000_45(9));
        return callScope.onDefault(new AObjectS48S0000000_45(10));
    }
}
