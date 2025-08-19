package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("im_push_setting_cache_bugfix")
/* renamed from: X.00ht, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C192600ht {
    public static final boolean LIZ;

    static {
        boolean booleanValue = true;
        try {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "im_push_setting_cache_bugfix", 31744, true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.IMCacheSwitchBugfix", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZ = booleanValue;
    }
}
