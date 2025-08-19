package X;

import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.player.sdk.api.ISensitiveSceneTransmitter;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;

/* renamed from: X.13hu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20124313hu implements ISensitiveSceneTransmitter {
    public final int LIZ() {
        int i;
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            i = 1;
        } else {
            i = -1;
        }
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            i = 3;
        }
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return 2;
        }
        return i;
    }
}
