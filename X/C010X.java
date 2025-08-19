package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("live_pre_connect")
/* renamed from: X.010X, reason: invalid class name */
/* loaded from: classes.dex */
public final class C010X {

    @Group(isDefault = true, value = "默认配置")
    public static final C0ZU0 LIZ = new C0ZU0();

    public static C0ZU0 LIZ() {
        try {
            ABManager aBManager = ABManager.getInstance();
            C0ZU0 c0zu0 = LIZ;
            C0ZU0 c0zu02 = (C0ZU0) aBManager.getValueSafely(true, "live_pre_connect", 31744, C0ZU0.class, c0zu0);
            if (c0zu02 != null) {
                return c0zu02;
            }
            return c0zu0;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.set.liv435", "gcon", "java/lang/Throwable", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
