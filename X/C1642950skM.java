package X;

import com.bytedance.android.live.profit.privilege.model.ReportType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0skM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public /* synthetic */ class C1642950skM {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ReportType.values().length];
        try {
            iArr[ReportType.SINGLE_SHOT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pro9.pro57.ProfitCheckServiceImpl$collectReportTask$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ReportType.MULTI_SHOT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.pro9.pro57.ProfitCheckServiceImpl$collectReportTask$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
