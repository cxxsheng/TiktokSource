package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.service.ScreenInBurnManageService;

/* renamed from: X.1FKD, reason: invalid class name */
/* loaded from: classes47.dex */
public /* synthetic */ class C1FKD {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ScreenInBurnManageService.ShiftLayoutType.values().length];
        try {
            iArr[ScreenInBurnManageService.ShiftLayoutType.TOP.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.screenburn.ScreenInBurnManageServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ScreenInBurnManageService.ShiftLayoutType.ACTION.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mai.screenburn.ScreenInBurnManageServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ScreenInBurnManageService.ShiftLayoutType.BOTTOM.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.mai.screenburn.ScreenInBurnManageServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
