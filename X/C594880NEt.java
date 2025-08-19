package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.hybrid.utils.LogLevel;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0NEt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public /* synthetic */ class C594880NEt {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LogLevel.values().length];
        try {
            iArr[LogLevel.D.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.LynxServiceInitTask$Companion$initLynxConfig$lynxServiceConfig$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LogLevel.E.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.le.ta.LynxServiceInitTask$Companion$initLynxConfig$lynxServiceConfig$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LogLevel.W.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.le.ta.LynxServiceInitTask$Companion$initLynxConfig$lynxServiceConfig$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LogLevel.V.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.le.ta.LynxServiceInitTask$Companion$initLynxConfig$lynxServiceConfig$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
