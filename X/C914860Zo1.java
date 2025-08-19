package X;

import com.bytedance.android.gamecp.common.setting.LiveInfraSettingKeys;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Zo1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C914860Zo1 {
    public static final C914830Zny LIZ = LiveInfraSettingKeys.LIVE_SAFETY_GUARD_CONFIG.getValue();

    @JvmStatic
    public static final void LIZ(final Throwable th, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SafetyGuard] ");
        sb.append(str);
        final String strRelease = StringBuilderCache.release(sb);
        C1EWE.LIZLLL("SafetyGuard", strRelease, th);
        if (LIZ.LIZ()) {
            final String str2 = "ttlive_safety_guard_log_type";
            ThreadPlus.submitRunnable(new Runnable() { // from class: X.0LOx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Ensure.ensureNotReachHereWithLogType(str2, th, strRelease);
                }
            });
        }
    }
}
