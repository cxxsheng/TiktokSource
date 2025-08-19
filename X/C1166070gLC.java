package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.delegate.intermedaite.SearchHistoryLastDelegate;

/* renamed from: X.0gLC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1166070gLC {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SearchHistoryLastDelegate.HistoryLast.values().length];
        LIZ = iArr;
        try {
            iArr[SearchHistoryLastDelegate.HistoryLast.TYPE_NONE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ada.SearchHistoryLastItemHolder$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[SearchHistoryLastDelegate.HistoryLast.TYPE_SHOW_MORE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.ada.SearchHistoryLastItemHolder$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[SearchHistoryLastDelegate.HistoryLast.TYPE_CLEAR_ALL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.d.ada.SearchHistoryLastItemHolder$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
