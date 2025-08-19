package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.PhysicalParametersType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Wug, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public /* synthetic */ class C842550Wug {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PhysicalParametersType.values().length];
        try {
            iArr[PhysicalParametersType.VOLUME_BY_TOUCH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.cou6.vi.ges.PhysicalParametersControlPresenter$observer$2$4$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PhysicalParametersType.VOLUME_BY_KEY_EVENT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.cla.cou6.vi.ges.PhysicalParametersControlPresenter$observer$2$4$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PhysicalParametersType.BRIGHTNESS.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.u.aw.cla.cou6.vi.ges.PhysicalParametersControlPresenter$observer$2$4$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
