package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("safe_mode_config_file_lazy_load_opt_ab")
/* renamed from: X.00hf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C191200hf {
    public static final boolean LIZ;

    static {
        boolean booleanValue = false;
        try {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "safe_mode_config_file_lazy_load_opt_ab", 31744, false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.SafeModeConfigFileLazyLoadOptAB", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZ = booleanValue;
    }
}
