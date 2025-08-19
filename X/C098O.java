package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.detail_page_panel.theme.DetailPagePanelTheme;

/* renamed from: X.098O, reason: invalid class name */
/* loaded from: classes45.dex */
public /* synthetic */ class C098O {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DetailPagePanelTheme.values().length];
        try {
            iArr[DetailPagePanelTheme.NIGHT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.det4.q.pre.lon10.DPPLongVideoDescViewPresenter$DPPChallengeClickableSpan$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
