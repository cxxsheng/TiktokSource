package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.business.ui.PrivacyDialogShowScene;

/* renamed from: X.0V9L, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0V9L {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PrivacyDialogShowScene.values().length];
        try {
            iArr[PrivacyDialogShowScene.LOGIN_BUTTON.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.onekey.AccountOneKeyLoginContainerFragment$bindComponents$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
