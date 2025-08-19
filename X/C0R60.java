package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.filter.view.api.FilterViewActionType;

/* renamed from: X.0R60, reason: invalid class name */
/* loaded from: classes9.dex */
public /* synthetic */ class C0R60 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FilterViewActionType.values().length];
        try {
            iArr[FilterViewActionType.OUTSIDE_TOUCH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.fi.co.EditFilterScene$createFilterView$4$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FilterViewActionType.TAB_CLICK.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.ga.ed.fi.co.EditFilterScene$createFilterView$4$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FilterViewActionType.CLEAR_MODE_CLICK.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.ga.ed.fi.co.EditFilterScene$createFilterView$4$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FilterViewActionType.APPLY_TO_ALL_CLICK.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.ga.ed.fi.co.EditFilterScene$createFilterView$4$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
