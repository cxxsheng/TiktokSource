package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("mall_in_app_push")
/* renamed from: X.00ix, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C199200ix {
    public static int LIZ() {
        int intValue = 1;
        try {
            intValue = ABManager.getInstance().getIntValue(true, "mall_in_app_push", 31744, 1);
            return intValue;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.ab.mal44", "gpuscon", "java/lang/Exception", ProfileManager.VERSION);
            return intValue;
        }
    }
}
