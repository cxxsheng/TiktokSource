package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ilasdk.jni.AERotateMode;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0QUb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public /* synthetic */ class C675300QUb {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AERotateMode.values().length];
        try {
            iArr[AERotateMode.ROTATE_CW_90.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.ser3.MemoriesThemeVideoServiceImpl$buildInfiniComposer$composer$1$1$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AERotateMode.ROTATE_CW_180.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mem1.ser3.MemoriesThemeVideoServiceImpl$buildInfiniComposer$composer$1$1$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AERotateMode.ROTATE_CW_270.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.mem1.ser3.MemoriesThemeVideoServiceImpl$buildInfiniComposer$composer$1$1$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
