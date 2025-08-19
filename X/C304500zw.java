package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@ABKey("splash_live_check_delay_time")
/* renamed from: X.00zw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C304500zw {
    @JvmStatic
    public static final long LIZ() {
        try {
            return ABManager.getInstance().getLongValue(true, "splash_live_check_delay_time", 31744, 0L);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.com1.spl.ab.spl54", "g", "java/lang/Exception", ProfileManager.VERSION);
            return 0L;
        }
    }
}
