package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.payment.SlideDragType;

/* renamed from: X.0UI9, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UI9 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SlideDragType.values().length];
        try {
            iArr[SlideDragType.TYPE_SLIDE_LEFT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pay.pre.PreviewSlideSeekBarPresenter$onBind$1$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SlideDragType.TYPE_SLIDE_RIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.pay.pre.PreviewSlideSeekBarPresenter$onBind$1$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
