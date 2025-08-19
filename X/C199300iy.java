package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("mall_in_app_push_request_show_fallback")
/* renamed from: X.00iy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C199300iy {
    public static int LIZ() {
        int intValue = 0;
        try {
            intValue = ABManager.getInstance().getIntValue(true, "mall_in_app_push_request_show_fallback", 31744, 0);
            return intValue;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.ab.mal20", "grecon", "java/lang/Exception", ProfileManager.VERSION);
            return intValue;
        }
    }
}
