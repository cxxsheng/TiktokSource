package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.TrackType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Wut, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public /* synthetic */ class C842680Wut {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TrackType.values().length];
        try {
            iArr[TrackType.VOLUME.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.cou6.vi.ges.PhysicalParametersControlPresenter$observer$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TrackType.BRIGHTNESS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.cla.cou6.vi.ges.PhysicalParametersControlPresenter$observer$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
