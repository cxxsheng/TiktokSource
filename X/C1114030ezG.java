package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.playlet.widget.PlayletAppWidgetGuideSource;

/* renamed from: X.0ezG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public /* synthetic */ class C1114030ezG {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PlayletAppWidgetGuideSource.values().length];
        try {
            iArr[PlayletAppWidgetGuideSource.HOMEPAGE_PLAYLET_TAB_VV_EXCEEDS_X.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.se.PlayletAppWidgetGuideServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PlayletAppWidgetGuideSource.ENTER_PAGE_WITH_UNLOCK_FEED_ADS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pla2.se.PlayletAppWidgetGuideServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
