package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.material.VideoCutDownloadStatusChangeEvent;

/* renamed from: X.0kUY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public /* synthetic */ class C1325630kUY {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VideoCutDownloadStatusChangeEvent.EventType.values().length];
        try {
            iArr[VideoCutDownloadStatusChangeEvent.EventType.IDLE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.choosepopup.ChoosePopupCapcutPanelFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VideoCutDownloadStatusChangeEvent.EventType.DOWNLOAD_START.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.choosepopup.ChoosePopupCapcutPanelFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VideoCutDownloadStatusChangeEvent.EventType.DOWNLOAD_ACTIVE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.choosepopup.ChoosePopupCapcutPanelFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VideoCutDownloadStatusChangeEvent.EventType.DOWNLOAD_PAUSED.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.choosepopup.ChoosePopupCapcutPanelFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VideoCutDownloadStatusChangeEvent.EventType.DOWNLOAD_FAILED.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.choosepopup.ChoosePopupCapcutPanelFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VideoCutDownloadStatusChangeEvent.EventType.INSTALLED.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.choosepopup.ChoosePopupCapcutPanelFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VideoCutDownloadStatusChangeEvent.EventType.DOWNLOAD_FINISHED.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.choosepopup.ChoosePopupCapcutPanelFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
