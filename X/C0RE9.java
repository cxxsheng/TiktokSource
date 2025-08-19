package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;

/* renamed from: X.0RE9, reason: invalid class name */
/* loaded from: classes9.dex */
public /* synthetic */ class C0RE9 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[EnableMode.values().length];
        LIZ = iArr;
        try {
            iArr[EnableMode.ENABLEMOEE_WITH_STATUS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ShortVideoFutureDelegate$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[EnableMode.ENABLEMOEE_FORCE_CLOSE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.ShortVideoFutureDelegate$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[EnableMode.ENABLEMOEE_FORCE_OPEN.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sho.ShortVideoFutureDelegate$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
