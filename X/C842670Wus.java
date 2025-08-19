package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.listener.VideoGestureListener;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Wus, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public /* synthetic */ class C842670Wus {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VideoGestureListener.ScrollMode.values().length];
        try {
            iArr[VideoGestureListener.ScrollMode.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.cou6.vi.ges.lis2.VideoGestureListener$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VideoGestureListener.ScrollMode.SEEK.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.cla.cou6.vi.ges.lis2.VideoGestureListener$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VideoGestureListener.ScrollMode.VOLUME.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.u.aw.cla.cou6.vi.ges.lis2.VideoGestureListener$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VideoGestureListener.ScrollMode.BRIGHTNESS.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.ie.u.aw.cla.cou6.vi.ges.lis2.VideoGestureListener$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
