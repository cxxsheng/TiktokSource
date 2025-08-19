package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.business.pushverify.PushVerifyStatus;

/* renamed from: X.0VJG, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0VJG {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PushVerifyStatus.values().length];
        try {
            iArr[PushVerifyStatus.ALLOWED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.pus28.PushVerifyLoginPadFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PushVerifyStatus.REJECTED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ac.bu.pus28.PushVerifyLoginPadFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PushVerifyStatus.EXPIRED.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ac.bu.pus28.PushVerifyLoginPadFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
