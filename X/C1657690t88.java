package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.feed.playcontrol.states.FeedVideoPlayState;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0t88, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public /* synthetic */ class C1657690t88 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FeedVideoPlayState.Type.values().length];
        try {
            iArr[FeedVideoPlayState.Type.RenderFirstFrame.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hor.f.playcontrol.pro171.seetogether.strategies.SeeTogetherVideoPlayStrategy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FeedVideoPlayState.Type.Resume.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.hor.f.playcontrol.pro171.seetogether.strategies.SeeTogetherVideoPlayStrategy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
