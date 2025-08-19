package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("im_skylight_fold_exp")
/* renamed from: X.0b35, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962640b35 {

    @Group(isDefault = true)
    public static final C960590azm LIZ;
    public static final boolean LIZIZ;
    public static final long LIZJ;
    public static final boolean LIZLLL;
    public static final boolean LJ;

    static {
        boolean z;
        C960590azm c960590azm = new C960590azm(false, 3, 1, false);
        LIZ = c960590azm;
        try {
            C960590azm c960590azm2 = (C960590azm) ABManager.getInstance().getValueSafely(true, "im_skylight_fold_exp", 31744, C960590azm.class, c960590azm);
            if (c960590azm2 != null) {
                c960590azm = c960590azm2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.IMSkylightFoldExt", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            c960590azm = LIZ;
        }
        boolean zLIZIZ = c960590azm.LIZIZ();
        LIZIZ = zLIZIZ;
        LIZJ = c960590azm.LIZJ() * 24 * 3600 * 1000;
        boolean z2 = false;
        if (c960590azm.LIZLLL() == 1 && zLIZIZ) {
            z = true;
        } else {
            z = false;
        }
        LIZLLL = z;
        if (c960590azm.LIZ() && zLIZIZ) {
            z2 = true;
        }
        LJ = z2;
    }
}
