package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("async_env_switch")
/* renamed from: X.00iu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C198900iu {
    public static final boolean LIZ;

    static {
        boolean z = true;
        try {
            if (!ABManager.getInstance().getBooleanValue(true, "async_env_switch", 31744, true)) {
                z = false;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.pe.asy.AsyncEnvSwitch", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZ = z;
    }
}
