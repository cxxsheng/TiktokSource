package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.feed.playcontrol.states.FeedFastSpeedState;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0ULr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C775040ULr {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FeedFastSpeedState.Type.values().length];
        try {
            iArr[FeedFastSpeedState.Type.EnterFastSpeed.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hor.f.playcontrol.pro171.co.strategies.CoreFeedFastSpeedStrategy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FeedFastSpeedState.Type.QuitFastSpeed.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.hor.f.playcontrol.pro171.co.strategies.CoreFeedFastSpeedStrategy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
