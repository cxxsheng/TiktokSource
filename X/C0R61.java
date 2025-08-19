package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.filter.view.api.FilterViewActionType;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterSeparateApplicationBtnFunction;

/* renamed from: X.0R61, reason: invalid class name */
/* loaded from: classes9.dex */
public /* synthetic */ class C0R61 {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[InfiniFilterSeparateApplicationBtnFunction.values().length];
        try {
            iArr[InfiniFilterSeparateApplicationBtnFunction.APPLY_TO_ALL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.fi.InfiniFilterUIComponent$createFilterView$filterView$4$8$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InfiniFilterSeparateApplicationBtnFunction.TO_SEPARATE_APPLICATION_PAGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.fi.InfiniFilterUIComponent$createFilterView$filterView$4$8$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[FilterViewActionType.values().length];
        try {
            iArr2[FilterViewActionType.OUTSIDE_TOUCH.ordinal()] = 1;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.inf.fi.InfiniFilterUIComponent$createFilterView$filterView$4$8$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[FilterViewActionType.TAB_CLICK.ordinal()] = 2;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.t.inf.fi.InfiniFilterUIComponent$createFilterView$filterView$4$8$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[FilterViewActionType.CLEAR_MODE_CLICK.ordinal()] = 3;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.t.inf.fi.InfiniFilterUIComponent$createFilterView$filterView$4$8$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[FilterViewActionType.APPLY_TO_ALL_CLICK.ordinal()] = 4;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.t.inf.fi.InfiniFilterUIComponent$createFilterView$filterView$4$8$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[FilterViewActionType.CUSTOM_BOTTOM_RIGHT_BTN_CLICK.ordinal()] = 5;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.t.inf.fi.InfiniFilterUIComponent$createFilterView$filterView$4$8$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[FilterViewActionType.TITLE_BAR_CONFIRM_CLICK.ordinal()] = 6;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.t.inf.fi.InfiniFilterUIComponent$createFilterView$filterView$4$8$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[FilterViewActionType.TITLE_BAR_CANCEL_CLICK.ordinal()] = 7;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.s.a.u.aw.t.inf.fi.InfiniFilterUIComponent$createFilterView$filterView$4$8$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[FilterViewActionType.TITLE_BAR_ADJUSTMENT_CLICK.ordinal()] = 8;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.s.a.u.aw.t.inf.fi.InfiniFilterUIComponent$createFilterView$filterView$4$8$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[FilterViewActionType.FILTER_SHOW.ordinal()] = 9;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.s.a.u.aw.t.inf.fi.InfiniFilterUIComponent$createFilterView$filterView$4$8$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
