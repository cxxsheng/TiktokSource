package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterSeparateApplicationBtnFunction;

/* renamed from: X.0R62, reason: invalid class name */
/* loaded from: classes9.dex */
public /* synthetic */ class C0R62 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[InfiniFilterSeparateApplicationBtnFunction.values().length];
        try {
            iArr[InfiniFilterSeparateApplicationBtnFunction.APPLY_TO_ALL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.adj1.InfiniAdjustmentComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InfiniFilterSeparateApplicationBtnFunction.TO_SEPARATE_APPLICATION_PAGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.adj1.InfiniAdjustmentComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
