package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.feed.playcontrol.states.FeedCardLifecycleState;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0t8A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public /* synthetic */ class C1657710t8A {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FeedCardLifecycleState.Type.values().length];
        try {
            iArr[FeedCardLifecycleState.Type.Resume.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hor.f.playcontrol.pro171.co.strategies.CoreFeedCardLifecycleStrategy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FeedCardLifecycleState.Type.Pause.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.hor.f.playcontrol.pro171.co.strategies.CoreFeedCardLifecycleStrategy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
