package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03bN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C916603bN {
    public static final BehaviorSubject<Boolean> LIZ;
    public static long LIZIZ;

    static {
        BehaviorSubject<Boolean> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        LIZ = behaviorSubjectCreateDefault;
    }

    public static boolean LIZ() {
        Boolean bool = (Boolean) LIZIZ().getValue();
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static BehaviorSubject LIZIZ() {
        boolean z;
        if (System.currentTimeMillis() - LIZIZ > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            boolean zIsUserAgreePrivacyPolicy = PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy();
            boolean zIsGuestMode = ComplianceServiceProvider.businessService().isGuestMode();
            boolean zIsTeenModeON = ComplianceServiceProvider.teenModeService().isTeenModeON();
            if (zIsUserAgreePrivacyPolicy && !zIsGuestMode && !zIsTeenModeON) {
                z = true;
            } else {
                z = false;
            }
            BehaviorSubject<Boolean> behaviorSubject = LIZ;
            if (!Intrinsics.areEqual(behaviorSubject.getValue(), Boolean.valueOf(z))) {
                behaviorSubject.onNext(Boolean.valueOf(z));
                LIZIZ = System.currentTimeMillis();
            }
        }
        return LIZ;
    }
}
