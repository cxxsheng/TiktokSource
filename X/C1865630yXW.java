package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("im_message_top_push_guide_opt")
/* renamed from: X.0yXW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1865630yXW {

    @Group(isDefault = true, value = "线上")
    public static final C1865640yXX LIZ;
    public static final C1865640yXX LIZIZ;
    public static final int LIZJ;
    public static final int LIZLLL;
    public static final boolean LJ;

    static {
        C1865640yXX c1865640yXX = new C1865640yXX(false, 3, 7, false);
        LIZ = c1865640yXX;
        try {
            C1865640yXX c1865640yXX2 = (C1865640yXX) ABManager.getInstance().getValueSafely(true, "im_message_top_push_guide_opt", 31744, C1865640yXX.class, c1865640yXX);
            if (c1865640yXX2 != null) {
                c1865640yXX = c1865640yXX2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.IMMessageTopPushGuideOptV3", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            c1865640yXX = LIZ;
        }
        LIZIZ = c1865640yXX;
        LIZJ = c1865640yXX.LIZLLL();
        LIZLLL = c1865640yXX.LIZJ();
        LJ = c1865640yXX.LIZIZ();
    }
}
