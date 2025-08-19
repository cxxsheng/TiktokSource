package X;

import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.AbTestManager;

/* renamed from: X.1Col, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2246001Col {
    public static int LIZ() {
        User userLIZIZ = C0FQE.LIZIZ();
        if ((userLIZIZ != null && userLIZIZ.isPhoneBinded()) || IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getExperimentService().LJJJ() == null) {
            return 10;
        }
        return AbTestManager.getInstance().getBindPhoneForIm();
    }
}
