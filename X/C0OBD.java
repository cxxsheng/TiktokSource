package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.common.view.HistoryChip;

/* renamed from: X.0OBD, reason: invalid class name */
/* loaded from: classes7.dex */
public /* synthetic */ class C0OBD {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[HistoryChip.Style.values().length];
        try {
            iArr[HistoryChip.Style.ICON.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.v.HistoryChip$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[HistoryChip.Style.TEXT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.com.v.HistoryChip$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
