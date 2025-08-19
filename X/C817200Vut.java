package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService;

/* renamed from: X.0Vut, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C817200Vut {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IParentalPlatformService.Role.values().length];
        try {
            iArr[IParentalPlatformService.Role.PARENT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pro1.TeenTimeLockMonitorV2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IParentalPlatformService.Role.CHILD.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.te.pro1.TeenTimeLockMonitorV2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
