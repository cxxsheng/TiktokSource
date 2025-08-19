package X;

import android.app.Activity;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.privacy.exp.LowVersionVisibilityTips;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;

/* renamed from: X.1D9k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2255411D9k {
    public static final void LIZIZ(Activity activity) {
        if (activity != null) {
            DuxToastV2.INSTANCE.LJFF(activity, new DuxToastContent.DuxToastTextContent((String) LowVersionVisibilityTips.LIZ.getValue()), null, new DuxToastCenterLocation(0, 0), 3000, false, false, false);
        }
    }

    public static final int LIZ(Aweme aweme) {
        AwemeStatus status;
        Integer realStatus;
        if (aweme != null && (status = aweme.getStatus()) != null && (realStatus = status.getRealStatus()) != null) {
            return realStatus.intValue();
        }
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        if (privacyPermissionService.LJJL(aweme)) {
            return 146;
        }
        if (privacyPermissionService.LJJIJL(aweme)) {
            return C2255511D9u.LIZIZ.LIZIZ();
        }
        if (privacyPermissionService.LJII(aweme)) {
            return 4;
        }
        if (privacyPermissionService.LJJJJLI(aweme)) {
            return 3;
        }
        if (privacyPermissionService.LJIIJJI(aweme)) {
            return 2;
        }
        if (privacyPermissionService.LJJIJIL(aweme)) {
            return 5;
        }
        if (privacyPermissionService.LIZ(aweme)) {
            return 1;
        }
        if (privacyPermissionService.LJJIJIIJIL(aweme)) {
            return 163;
        }
        if (privacyPermissionService.LJIJI(aweme)) {
            return 164;
        }
        if (privacyPermissionService.LJFF(aweme)) {
            return 0;
        }
        return -1;
    }
}
