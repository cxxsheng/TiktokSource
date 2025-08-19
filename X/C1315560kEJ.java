package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.ChangeType;

/* renamed from: X.0kEJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public /* synthetic */ class C1315560kEJ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ChangeType.values().length];
        try {
            iArr[ChangeType.Open.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tim6.ui.ModifyTimeLockActivity$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ChangeType.Close.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com6.pro1.tim6.ui.ModifyTimeLockActivity$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ChangeType.ModifyPwd.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com6.pro1.tim6.ui.ModifyTimeLockActivity$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ChangeType.UnKnow.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.com6.pro1.tim6.ui.ModifyTimeLockActivity$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
