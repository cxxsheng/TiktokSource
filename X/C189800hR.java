package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("ec_live_to_mall_config")
/* renamed from: X.00hR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C189800hR {
    public static final C1026570ciC LIZ;

    static {
        C1026570ciC c1026570ciC;
        try {
            c1026570ciC = (C1026570ciC) ABManager.getInstance().getValueSafely(true, "ec_live_to_mall_config", 31744, C1026570ciC.class, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.vid16.ab.ECLiveToMallConfig", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            c1026570ciC = null;
        }
        LIZ = c1026570ciC;
    }
}
