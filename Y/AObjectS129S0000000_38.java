package Y;

import X.C19342910fA;
import com.ss.android.ugc.aweme.experiment.AppLogPullSettingsDelay;
import com.ss.android.ugc.aweme.experiment.AppLogPullSettingsDelay$onBackground$1;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes33.dex */
public class AObjectS129S0000000_38 implements Function1 {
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

    public AObjectS129S0000000_38(int i) {
        this.$t = i;
    }

    public static final Object invoke$2(AObjectS129S0000000_38 aObjectS129S0000000_38, Object obj) {
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS129S0000000_38 aObjectS129S0000000_38, Object obj) {
        ((C19342910fA) obj).LIZJ = true;
        return null;
    }

    public static final Object invoke$0(AObjectS129S0000000_38 aObjectS129S0000000_38, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(4, new AObjectS42S0000000_38(0));
        return callScope.onDefault(new AObjectS42S0000000_38(1));
    }

    public static final Object invoke$1(AObjectS129S0000000_38 aObjectS129S0000000_38, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            BuildersKt__Builders_commonKt.launch$default(AppLogPullSettingsDelay.a, null, null, new AppLogPullSettingsDelay$onBackground$1(null), 3, null);
        }
        return Unit.INSTANCE;
    }
}
