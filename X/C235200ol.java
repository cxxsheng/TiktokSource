package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("live_ttnet_bridge")
/* renamed from: X.00ol, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C235200ol {
    public static boolean LIZ() {
        boolean booleanValue = false;
        try {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "live_ttnet_bridge", 31744, false);
            return booleanValue;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.liv717", "isena", "java/lang/Exception", ProfileManager.VERSION);
            return booleanValue;
        }
    }
}
