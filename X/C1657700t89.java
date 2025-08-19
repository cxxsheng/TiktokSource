package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.feed.playcontrol.states.FeedVideoPlayState;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0t89, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public /* synthetic */ class C1657700t89 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FeedVideoPlayState.Type.values().length];
        try {
            iArr[FeedVideoPlayState.Type.Pause.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hor.f.playcontrol.pro171.singlepinch.strategies.SinglePinchVideoStrategy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
