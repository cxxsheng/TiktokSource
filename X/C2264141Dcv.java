package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.browserecord.BrowseRecordView;

/* renamed from: X.1Dcv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public /* synthetic */ class C2264141Dcv {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BrowseRecordView.ToolbarShowState.values().length];
        try {
            iArr[BrowseRecordView.ToolbarShowState.SHOW_ALL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bro3.BrowseRecordView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BrowseRecordView.ToolbarShowState.SHOW_POST_REACH_MODULE_ONLY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bro3.BrowseRecordView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BrowseRecordView.ToolbarShowState.SHOW_BROWSE_COUNT_ONLY.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.bro3.BrowseRecordView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BrowseRecordView.ToolbarShowState.HIDE_ALL.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.bro3.BrowseRecordView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
