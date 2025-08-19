package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@ABKey("enable_memory_leak_fix_v1")
/* renamed from: X.00om, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C235300om {
    @JvmStatic
    public static final boolean LIZ() {
        boolean booleanValue = true;
        try {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "enable_memory_leak_fix_v1", 31744, true);
            return booleanValue;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.mem23", "isena", "java/lang/Exception", ProfileManager.VERSION);
            return booleanValue;
        }
    }
}
