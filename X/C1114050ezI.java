package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.playlet.widget.PlayletAppWidgetGuideSource;

/* renamed from: X.0ezI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public /* synthetic */ class C1114050ezI {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PlayletAppWidgetGuideSource.values().length];
        try {
            iArr[PlayletAppWidgetGuideSource.PLAYLET_SERIES_STAY_TIME_ENOUGH_WHEN_PLAY_COMPLETED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.cen.w.PlayletPageAppWidgetGuideHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PlayletAppWidgetGuideSource.LEAVE_PLAYLET_PAGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pla2.cen.w.PlayletPageAppWidgetGuideHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
