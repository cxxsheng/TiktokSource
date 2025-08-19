package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.feed.playcontrol.states.FeedPhotosPlayControlState;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0URk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C776530URk {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FeedPhotosPlayControlState.Type.values().length];
        try {
            iArr[FeedPhotosPlayControlState.Type.Play.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hor.f.playcontrol.pro171.co.strategies.CoreFeedPlayControlStrategy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FeedPhotosPlayControlState.Type.Resume.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.hor.f.playcontrol.pro171.co.strategies.CoreFeedPlayControlStrategy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FeedPhotosPlayControlState.Type.Pause.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.u.aw.hor.f.playcontrol.pro171.co.strategies.CoreFeedPlayControlStrategy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
