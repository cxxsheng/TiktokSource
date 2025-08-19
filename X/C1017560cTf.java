package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.netdetector.fetchfeed.FetchFeedDetectorManager;
import com.ss.android.ugc.network.observer.NetworkState;

/* renamed from: X.0cTf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public /* synthetic */ class C1017560cTf {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[FetchFeedDetectorManager.FeedNullNetNotifyUIHelper.ActionType.values().length];
        try {
            iArr[FetchFeedDetectorManager.FeedNullNetNotifyUIHelper.ActionType.SHOW_TOAST.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.net5.fet2.FetchFeedDetectorManager$FeedNullNetNotifyUIHelper$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FetchFeedDetectorManager.FeedNullNetNotifyUIHelper.ActionType.SHOW_BAR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.net5.fet2.FetchFeedDetectorManager$FeedNullNetNotifyUIHelper$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FetchFeedDetectorManager.FeedNullNetNotifyUIHelper.ActionType.SHOW_NO_NET_SCREEN.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.f.net5.fet2.FetchFeedDetectorManager$FeedNullNetNotifyUIHelper$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[NetworkState.values().length];
        try {
            iArr2[NetworkState.NETWORK_GOOD.ordinal()] = 1;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.f.net5.fet2.FetchFeedDetectorManager$FeedNullNetNotifyUIHelper$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[NetworkState.NO_NETWORK.ordinal()] = 2;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.f.net5.fet2.FetchFeedDetectorManager$FeedNullNetNotifyUIHelper$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[NetworkState.UNKNOWN_STATUS.ordinal()] = 3;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.f.net5.fet2.FetchFeedDetectorManager$FeedNullNetNotifyUIHelper$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
