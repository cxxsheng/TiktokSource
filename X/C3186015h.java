package X;

import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

@SettingsKey("safe_mobile_support_change_mobile")
/* renamed from: X.015h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3186015h {
    public static final boolean LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Boolean] */
    static {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.TRUE;
        }
        LIZ = ((Boolean) callScope.getCallResult().value).booleanValue();
    }
}
