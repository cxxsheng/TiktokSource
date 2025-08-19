package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.visualsearch.ui.SearchHistoryStatus;

/* renamed from: X.04D2, reason: invalid class name */
/* loaded from: classes12.dex */
public /* synthetic */ class C04D2 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SearchHistoryStatus.values().length];
        try {
            iArr[SearchHistoryStatus.EMPTY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis1.ui.SearchHistoryStatusView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchHistoryStatus.ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.vis1.ui.SearchHistoryStatusView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
