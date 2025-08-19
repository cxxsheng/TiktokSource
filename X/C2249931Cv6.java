package X;

import android.content.Context;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.mute.mutebusiness.settings.MuteOpenDouyinApplyOnAccessibilitySettings;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cv6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2249931Cv6 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() && C0HU0.LIZ && !TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn()) {
            if (MuteOpenDouyinApplyOnAccessibilitySettings.LIZ() || !C0HHR.LIZIZ(context)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
