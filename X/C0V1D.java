package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.business.common.Step;

/* renamed from: X.0V1D, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0V1D {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Step.values().length];
        try {
            iArr[Step.UPDATE_PASSWORD_PASSWORD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.updatepassword.UpdatePasswordFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.UPDATE_PASSWORD_VERIFY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ac.bu.updatepassword.UpdatePasswordFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
