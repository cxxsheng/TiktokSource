package X;

import com.bytedance.android.livesdk.revenue.service.effect.LivePlayerEffectLogLevel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0ZaH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final /* synthetic */ class C906340ZaH {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LivePlayerEffectLogLevel.values().length];
        try {
            iArr[LivePlayerEffectLogLevel.LevelVerbose.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.rev1.se.pullstream.LivePlayerClientImplKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LivePlayerEffectLogLevel.LevelDebug.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.rev1.se.pullstream.LivePlayerClientImplKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LivePlayerEffectLogLevel.LevelInfo.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.rev1.se.pullstream.LivePlayerClientImplKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LivePlayerEffectLogLevel.LevelWarn.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.li.rev1.se.pullstream.LivePlayerClientImplKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LivePlayerEffectLogLevel.LevelError.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.li.rev1.se.pullstream.LivePlayerClientImplKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
