package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.b2c.manager.EnterPriseChangeKeva;

/* renamed from: X.155p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public /* synthetic */ class C205058155p {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[EnterPriseChangeKeva.ExitMethod.values().length];
        try {
            iArr[EnterPriseChangeKeva.ExitMethod.SHOW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.b2.man.EnterPriseChangeKeva$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[EnterPriseChangeKeva.ExitMethod.CLICK.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.b2.man.EnterPriseChangeKeva$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[EnterPriseChangeKeva.ExitMethod.CLOSE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.b2.man.EnterPriseChangeKeva$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
