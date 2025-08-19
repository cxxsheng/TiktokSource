package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.payment.autounlock.IAPAutoUnlockStatus;

/* renamed from: X.0UI2, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UI2 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IAPAutoUnlockStatus.values().length];
        try {
            iArr[IAPAutoUnlockStatus.OPEN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.autounlock.IAPAutoUnlockViewModel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IAPAutoUnlockStatus.CLOSE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pay.autounlock.IAPAutoUnlockViewModel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
