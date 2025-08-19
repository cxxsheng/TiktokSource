package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.business.ui.KeyboardAction;

/* renamed from: X.0VGG, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0VGG {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[KeyboardAction.values().length];
        try {
            iArr[KeyboardAction.HIDE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ui.AccountEmailInputComponent$init$1$6$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[KeyboardAction.SHOW.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ac.bu.ui.AccountEmailInputComponent$init$1$6$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
