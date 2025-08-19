package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.detail_page_panel.ui.DetailPagePanelLayout;

/* renamed from: X.0hwD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1227460hwD {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DetailPagePanelLayout.DetailPagePanelState.values().length];
        try {
            iArr[DetailPagePanelLayout.DetailPagePanelState.STATE_HIDDEN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.det4.ui.DetailPagePanelLayout$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DetailPagePanelLayout.DetailPagePanelState.STATE_DRAGGING.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.det4.ui.DetailPagePanelLayout$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DetailPagePanelLayout.DetailPagePanelState.STATE_COLLAPSED.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.f.det4.ui.DetailPagePanelLayout$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DetailPagePanelLayout.DetailPagePanelState.STATE_EXPANDED.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.f.det4.ui.DetailPagePanelLayout$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DetailPagePanelLayout.DetailPagePanelState.STATE_SETTLING.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.f.det4.ui.DetailPagePanelLayout$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DetailPagePanelLayout.DetailPagePanelState.STATE_HOLD.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.f.det4.ui.DetailPagePanelLayout$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
