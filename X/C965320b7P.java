package X;

import Y.AObjectS31S0000000_23;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

@SettingsKey("enable_device_register_opt")
/* renamed from: X.0b7P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965320b7P {

    @Group
    public static final C1993907kk LIZ = new C1993907kk(true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new AObjectS31S0000000_23(4));
    public static final boolean LIZJ;
    public static final boolean LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Boolean] */
    static {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        LIZJ = ((Boolean) callScope.getCallResult().value).booleanValue();
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope2.getCallResult().value = Boolean.TRUE;
        callScope2.setHasMatched(true);
        if (!callScope2.getHasMatched()) {
            callScope2.getCallResult().value = Boolean.FALSE;
        }
        LIZLLL = ((Boolean) callScope2.getCallResult().value).booleanValue();
    }
}
