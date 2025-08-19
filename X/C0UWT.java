package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.model.router.RelatedAnimationType;

/* renamed from: X.0UWT, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UWT {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RelatedAnimationType.values().length];
        try {
            iArr[RelatedAnimationType.SLIDE_RIGHT_LEFT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mo.ro.RelatedAnimationType$animation$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RelatedAnimationType.PAGE_COMPLEX.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mo.ro.RelatedAnimationType$animation$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RelatedAnimationType.SCALE_IN_FADE_OUT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.mo.ro.RelatedAnimationType$animation$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
