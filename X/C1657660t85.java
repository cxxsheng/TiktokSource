package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.feed.playcontrol.states.FeedCardState;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0t85, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public /* synthetic */ class C1657660t85 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FeedCardState.Type.values().length];
        try {
            iArr[FeedCardState.Type.Select.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hor.f.playcontrol.pro171.seetogether.strategies.SeeTogetherCardStrategy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FeedCardState.Type.Refresh.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.hor.f.playcontrol.pro171.seetogether.strategies.SeeTogetherCardStrategy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
