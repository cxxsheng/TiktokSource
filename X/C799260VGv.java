package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodName;

/* renamed from: X.0VGv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C799260VGv {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LoginMethodName.values().length];
        try {
            iArr[LoginMethodName.PHONE_NUMBER_PASS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.log4.aut7.cal1.LoginCallbackManager$onAccountBeingRemoved$dmtDialog$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LoginMethodName.PHONE_SMS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ac.bu.log4.aut7.cal1.LoginCallbackManager$onAccountBeingRemoved$dmtDialog$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LoginMethodName.THIRD_PARTY.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ac.bu.log4.aut7.cal1.LoginCallbackManager$onAccountBeingRemoved$dmtDialog$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
