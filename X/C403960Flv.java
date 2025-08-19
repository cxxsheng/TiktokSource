package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("im_message_top_push_guide_opt_v2")
/* renamed from: X.0Flv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C403960Flv {

    @Group(isDefault = true, value = "线上")
    public static final C403950Flu LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;
    public static final boolean LJ;
    public static final boolean LJFF;

    static {
        boolean z;
        boolean z2;
        C403950Flu c403950Flu = new C403950Flu(false, 2, false);
        LIZ = c403950Flu;
        try {
            C403950Flu c403950Flu2 = (C403950Flu) ABManager.getInstance().getValueSafely(true, "im_message_top_push_guide_opt_v2", 31744, C403950Flu.class, c403950Flu);
            if (c403950Flu2 != null) {
                c403950Flu = c403950Flu2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.IMMessageTopPushGuideOptV3V2", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            c403950Flu = LIZ;
        }
        LIZIZ = c403950Flu.LIZ();
        boolean z3 = true;
        if (c403950Flu.LIZLLL() == 2 && c403950Flu.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        LIZJ = z;
        if (c403950Flu.LIZLLL() == 3 && c403950Flu.LIZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZLLL = z2;
        LJ = z | z2;
        if (!c403950Flu.LIZIZ() || !c403950Flu.LIZ()) {
            z3 = false;
        }
        LJFF = z3;
    }
}
