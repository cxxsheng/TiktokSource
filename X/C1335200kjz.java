package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.trends.network.TrendsDetailMusicCollectBubbleDismissEvent;

/* renamed from: X.0kjz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public /* synthetic */ class C1335200kjz {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TrendsDetailMusicCollectBubbleDismissEvent.values().length];
        try {
            iArr[TrendsDetailMusicCollectBubbleDismissEvent.Uncollected.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tre.vie5.TrendsDetailMusicCollectViewModel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TrendsDetailMusicCollectBubbleDismissEvent.Scroll.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.tre.vie5.TrendsDetailMusicCollectViewModel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TrendsDetailMusicCollectBubbleDismissEvent.Pause.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.tre.vie5.TrendsDetailMusicCollectViewModel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
