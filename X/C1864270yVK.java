package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("im_message_top_push_guide_opt_preload")
/* renamed from: X.0yVK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1864270yVK {
    public static final boolean LIZ;

    static {
        boolean zLIZ;
        boolean booleanValue = true;
        try {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "im_message_top_push_guide_opt_preload", 31744, true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.IMMessageTopPushGuideOptV3Preload", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        C1865640yXX c1865640yXX = C1865630yXW.LIZ;
        if (C1121790fBm.LIZ) {
            zLIZ = false;
        } else {
            zLIZ = C1865630yXW.LIZIZ.LIZ();
        }
        LIZ = booleanValue & zLIZ;
    }
}
