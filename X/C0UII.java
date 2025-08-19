package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.event.AccountEventCode;

/* renamed from: X.0UII, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UII {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AccountEventCode.values().length];
        try {
            iArr[AccountEventCode.GENERAL_NOTIFY_FINISH_VERIFICATION.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.mod18.DYModifyMobileActivity$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
