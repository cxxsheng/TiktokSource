package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ott.cast.entity.play.PlayState;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1D7F, reason: invalid class name */
/* loaded from: classes44.dex */
public /* synthetic */ class C1D7F {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PlayState.values().length];
        try {
            iArr[PlayState.UNKNOWN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro11.ini.l.LiveCastBusinessConvertUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PlayState.LOADING.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pro11.ini.l.LiveCastBusinessConvertUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PlayState.PLAYING.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pro11.ini.l.LiveCastBusinessConvertUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PlayState.PAUSED.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.pro11.ini.l.LiveCastBusinessConvertUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PlayState.STOP.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.pro11.ini.l.LiveCastBusinessConvertUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PlayState.COMPLETE.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.pro11.ini.l.LiveCastBusinessConvertUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
