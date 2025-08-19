package X;

import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.setting.performance.StudioCreate24StoryPublishMateStorySwitch;

/* renamed from: X.0TSO, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TSO {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZIZ() {
        if (!PrivacyPermissionService.LIZIZ.LJJ() && LIZLLL()) {
            C118W.LIZIZ.LJFF();
            return 164;
        }
        return 146;
    }

    public static boolean LIZLLL() {
        if (C19362310iI.LIZIZ.LJIIIIZZ() && ((Boolean) StudioCreate24StoryPublishMateStorySwitch.LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    public static int LIZ(boolean z) {
        if (!PrivacyPermissionService.LIZIZ.LJJ() && LIZLLL()) {
            if (C118W.LIZIZ.LJFF() || !z) {
                return 163;
            }
            return 2;
        }
        return 2;
    }

    public static int LIZJ(Integer num, boolean z) {
        if (num == null) {
            return LIZ(z);
        }
        return num.intValue();
    }
}
