package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.filter.view.api.FilterCompareBtnEvent;

/* renamed from: X.0UI4, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UI4 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FilterCompareBtnEvent.values().length];
        try {
            iArr[FilterCompareBtnEvent.TOUCHING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.fi.InfiniFilterUIComponent$createFilterView$filterView$4$6$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FilterCompareBtnEvent.TOUCHING_END.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.fi.InfiniFilterUIComponent$createFilterView$filterView$4$6$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
