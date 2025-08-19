package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("auto_boot_preload_so")
/* renamed from: X.014L, reason: invalid class name */
/* loaded from: classes.dex */
public final class C014L {

    @Group(isDefault = true, value = "默认配置")
    public static final C014M LIZ = new C014M();

    public static C014M LIZ() {
        try {
            ABManager aBManager = ABManager.getInstance();
            C014M c014m = LIZ;
            C014M c014m2 = (C014M) aBManager.getValueSafely(true, "auto_boot_preload_so", 31744, C014M.class, c014m);
            if (c014m2 != null) {
                return c014m2;
            }
            return c014m;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.aut57", "gcon", "java/lang/Exception", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
