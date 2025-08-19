package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("enable_skylight_vh_refactor_performance")
/* renamed from: X.0yCU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1852590yCU {

    @Group(isDefault = true, value = "关闭")
    public static final C1852600yCV LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;
    public static final int LIZLLL;
    public static final int LJ;

    static {
        C1852600yCV c1852600yCV = new C1852600yCV(false, false, 5, 5);
        LIZ = c1852600yCV;
        try {
            C1852600yCV c1852600yCV2 = (C1852600yCV) ABManager.getInstance().getValueSafely(true, "enable_skylight_vh_refactor_performance", 31744, C1852600yCV.class, c1852600yCV);
            if (c1852600yCV2 != null) {
                c1852600yCV = c1852600yCV2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.vh.EnableSkylightVHRefactorPerformance", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            c1852600yCV = LIZ;
        }
        LIZIZ = c1852600yCV.LIZJ();
        LIZJ = c1852600yCV.LIZIZ();
        LIZLLL = c1852600yCV.LIZ();
        LJ = c1852600yCV.LJ();
    }
}
