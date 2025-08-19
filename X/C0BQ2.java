package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.VideoHeightType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0BQ2, reason: invalid class name */
/* loaded from: classes52.dex */
public /* synthetic */ class C0BQ2 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VideoHeightType.values().length];
        try {
            iArr[VideoHeightType.MIN_HEIGHT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.cou6.vi.ren.VideoRenderSizeChangePresenter$initComponent$1$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VideoHeightType.DEFAULT_HEIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.cla.cou6.vi.ren.VideoRenderSizeChangePresenter$initComponent$1$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
