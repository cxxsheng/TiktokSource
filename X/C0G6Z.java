package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feedliveshare.screen.fragment.FlsFragmentTab;

/* renamed from: X.0G6Z, reason: invalid class name */
/* loaded from: classes2.dex */
public /* synthetic */ class C0G6Z {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FlsFragmentTab.values().length];
        try {
            iArr[FlsFragmentTab.Live.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fee4.rep1.FeedLiveShareReportHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FlsFragmentTab.Publish.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fee4.rep1.FeedLiveShareReportHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FlsFragmentTab.Favorite.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.fee4.rep1.FeedLiveShareReportHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
