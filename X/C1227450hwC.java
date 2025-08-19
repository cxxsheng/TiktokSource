package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.detail_page_panel.ui.DetailPagePanelLayout;

/* renamed from: X.0hwC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1227450hwC {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DetailPagePanelLayout.DetailPagePanelState.values().length];
        try {
            iArr[DetailPagePanelLayout.DetailPagePanelState.STATE_COLLAPSED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.det4.ui.DetailPagePanelLayout$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DetailPagePanelLayout.DetailPagePanelState.STATE_EXPANDED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.det4.ui.DetailPagePanelLayout$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DetailPagePanelLayout.DetailPagePanelState.STATE_HIDDEN.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.f.det4.ui.DetailPagePanelLayout$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DetailPagePanelLayout.DetailPagePanelState.STATE_HOLD.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.f.det4.ui.DetailPagePanelLayout$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
