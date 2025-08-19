package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;

/* renamed from: X.0G70, reason: invalid class name */
/* loaded from: classes2.dex */
public /* synthetic */ class C0G70 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LiveDataWrapper.STATUS.values().length];
        LIZ = iArr;
        try {
            iArr[LiveDataWrapper.STATUS.SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inf2.InfoStickerHolder$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[LiveDataWrapper.STATUS.ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.inf2.InfoStickerHolder$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[LiveDataWrapper.STATUS.LOADING.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.inf2.InfoStickerHolder$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[LiveDataWrapper.STATUS.PROGRESS.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.inf2.InfoStickerHolder$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
