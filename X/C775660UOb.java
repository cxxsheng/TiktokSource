package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.feed.playcontrol.states.FeedPinchPlayState;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UOb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C775660UOb {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FeedPinchPlayState.Type.values().length];
        try {
            iArr[FeedPinchPlayState.Type.Play.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hor.f.playcontrol.pro171.co.strategies.CoreFeedPinchPlayStrategy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FeedPinchPlayState.Type.Pause.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.hor.f.playcontrol.pro171.co.strategies.CoreFeedPinchPlayStrategy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
