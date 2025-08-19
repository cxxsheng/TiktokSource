package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@ABKey("enable_ecom_desktop_icon")
/* renamed from: X.00zu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C304300zu {
    @JvmStatic
    public static final int LIZ() {
        try {
            return ABManager.getInstance().getIntValue(true, "enable_ecom_desktop_icon", 31744, 0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mar.im.se.ena2", "g", "java/lang/Throwable", ProfileManager.VERSION);
            return 0;
        }
    }
}
