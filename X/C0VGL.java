package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.business.ui.OverseasKeyboardAction;

/* renamed from: X.0VGL, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0VGL {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[OverseasKeyboardAction.values().length];
        try {
            iArr[OverseasKeyboardAction.HIDE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ui.AccountOverseasInputComponent$init$1$6$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[OverseasKeyboardAction.SHOW.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ac.bu.ui.AccountOverseasInputComponent$init$1$6$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
