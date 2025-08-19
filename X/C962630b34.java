package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("im_multi_search_optimize")
/* renamed from: X.0b34, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962630b34 {

    @Group(isDefault = true, value = "默认关")
    public static final C958860awz LIZ;
    public static final boolean LIZIZ;
    public static final int LIZJ;
    public static final boolean LIZLLL;

    static {
        boolean z;
        C958860awz c958860awz = new C958860awz(false, false, 3, false);
        LIZ = c958860awz;
        try {
            C958860awz c958860awz2 = (C958860awz) ABManager.getInstance().getValueSafely(true, "im_multi_search_optimize", 31744, C958860awz.class, c958860awz);
            if (c958860awz2 != null) {
                c958860awz = c958860awz2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.IMSearchSpaceOpt", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            c958860awz = LIZ;
        }
        boolean z2 = true;
        if (c958860awz.LIZ() && c958860awz.LJ()) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        LIZJ = c958860awz.LIZJ();
        if (!c958860awz.LIZ() || !c958860awz.LIZLLL()) {
            z2 = false;
        }
        LIZLLL = z2;
    }
}
