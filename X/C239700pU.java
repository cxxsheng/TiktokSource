package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("enable_edit_page_local_life_component_op")
/* renamed from: X.00pU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C239700pU {
    public static boolean LIZ() {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.rec2.p.inf127", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (1 == ABManager.getInstance().getIntValue(true, "enable_edit_page_local_life_component_op", 31744, 1)) {
            return true;
        }
        return false;
    }
}
