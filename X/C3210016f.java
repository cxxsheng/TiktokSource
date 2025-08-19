package X;

import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.JvmStatic;

@SettingsKey("enable_high_quality_video")
/* renamed from: X.016f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3210016f {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    @JvmStatic
    public static final boolean LIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.TRUE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }
}
