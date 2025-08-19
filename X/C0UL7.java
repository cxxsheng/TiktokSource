package X;

import com.bytedance.android.livesdk.interactivity.interactive.dialog.util.Quarter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UL7, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UL7 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Quarter.values().length];
        try {
            iArr[Quarter.LEFT_TOP.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.int5.di.uti.VSMsgBoardGradientUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Quarter.LEFT_BOTTOM.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.int.int5.di.uti.VSMsgBoardGradientUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Quarter.RIGHT_TOP.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.int.int5.di.uti.VSMsgBoardGradientUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Quarter.RIGHT_BOTTOM.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.li.int.int5.di.uti.VSMsgBoardGradientUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
