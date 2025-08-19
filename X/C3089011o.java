package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("im_enable_FTS_search_optimize")
/* renamed from: X.011o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3089011o {

    @Group(isDefault = true, value = "线上")
    public static final C1857470yKM LIZ;
    public static final C1857470yKM LIZIZ;

    static {
        C1857470yKM c1857470yKM = new C1857470yKM(false, true, true, true, true, true, true, true, 100, true);
        LIZ = c1857470yKM;
        try {
            C1857470yKM c1857470yKM2 = (C1857470yKM) ABManager.getInstance().getValueSafely(true, "im_enable_FTS_search_optimize", 31744, C1857470yKM.class, c1857470yKM);
            if (c1857470yKM2 != null) {
                c1857470yKM = c1857470yKM2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ab.ImFTSNormalOptimize", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            c1857470yKM = LIZ;
        }
        LIZIZ = c1857470yKM;
    }
}
