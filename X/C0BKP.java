package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.teen.search.model.TeenSearchHistoryLast;

/* renamed from: X.0BKP, reason: invalid class name */
/* loaded from: classes52.dex */
public /* synthetic */ class C0BKP {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TeenSearchHistoryLast.values().length];
        try {
            iArr[TeenSearchHistoryLast.TYPE_SHOW_MORE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.sea.ui.ada.TeenSearchHistoryLastDelegate$TeenSearchHistoryLastViewHolder$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TeenSearchHistoryLast.TYPE_CLEAR_ALL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.te.sea.ui.ada.TeenSearchHistoryLastDelegate$TeenSearchHistoryLastViewHolder$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
