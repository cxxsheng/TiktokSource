package X;

import com.bytedance.android.ug.legacy.material.settings.MaterialSchemaLaunchTimeoutConfig;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

/* renamed from: X.0esB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1109640esB {
    public static final Keva LIZ = Keva.getRepo("MaterialAwemeHelper");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Boolean] */
    public static boolean LIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        boolean z = false;
        if (Lego.INSTANCE.isColdBoot() && PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() && !ComplianceServiceProvider.businessService().isGuestMode()) {
            Keva keva = LIZ;
            if ((System.currentTimeMillis() - keva.getLong("KEVA_KEY_IS_NEWLY_INSTALLED", 0L)) / 3600000 < MaterialSchemaLaunchTimeoutConfig.LIZ() && !keva.getBoolean("KEVA_KEY_HAS_POP_VIEW_SHOWN", false) && !keva.getBoolean("KEVA_KEY_HAS_LAUNCHED", false) && !ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                z = true;
            }
        }
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(z);
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }
}
