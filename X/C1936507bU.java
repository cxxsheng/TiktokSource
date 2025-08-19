package X;

import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.livesdk.config.LIVE_ANIMATION_CENTER_CONTROLLER;
import com.bytedance.android.livesdk.config.LiveAnimationRuleConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.07bU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1936507bU {
    public static boolean LIZ() {
        try {
            LiveAnimationRuleConfig value = LIVE_ANIMATION_CENTER_CONTROLLER.INSTANCE.getValue();
            if (value != null) {
                if (value.enable) {
                    return true;
                }
                return false;
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.con1.set.too25", "isaniceop", "java/lang/Exception", ProfileManager.VERSION);
            SafetyGuard.ensureNotReachHere(e, "live animation center setting error.");
            return true;
        }
    }
}
