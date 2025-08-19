package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("locallife_dsl_cell_type")
/* renamed from: X.01JR, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01JR {
    public static boolean LIZ() {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ex.liv711", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (1 != ABManager.getInstance().getIntValue(true, "locallife_dsl_cell_type", 31744, 0)) {
            return false;
        }
        return true;
    }
}
