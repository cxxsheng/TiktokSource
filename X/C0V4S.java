package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileStep;

/* renamed from: X.0V4S, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0V4S {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ModifyMobileStep.values().length];
        try {
            iArr[ModifyMobileStep.VERIFY_NEW_NUMBER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.mod18.ModifyMobileInputCodeFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ModifyMobileStep.VERIFY_ORIGINAL_NUMBER.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ac.bu.mod18.ModifyMobileInputCodeFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
