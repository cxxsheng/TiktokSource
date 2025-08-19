package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.school.detail.ui.SchoolFlexLayoutConfig;

/* renamed from: X.0Xzm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public /* synthetic */ class C871190Xzm {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SchoolFlexLayoutConfig.Style.values().length];
        try {
            iArr[SchoolFlexLayoutConfig.Style.GRIDS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sch.de.ui.SchoolDetailFlexLayout$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SchoolFlexLayoutConfig.Style.SPLICING.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sch.de.ui.SchoolDetailFlexLayout$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
