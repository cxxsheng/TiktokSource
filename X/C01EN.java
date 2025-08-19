package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@ABKey("oppo_inflate_array_thread_safe_fix")
/* renamed from: X.01EN, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01EN {
    public static final int LIZ;

    static {
        int i = 0;
        try {
            i = Keva.getRepo("ab_repo_cold_boot").getInt("keva_oppo_inflate_array_thread_safe_fix", 0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.OppoInflaterArrayThreadSafeFix", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
        LIZ = i;
    }

    @JvmStatic
    public static final void LIZ() {
        Keva.getRepo("ab_repo_cold_boot").storeInt("keva_oppo_inflate_array_thread_safe_fix", ABManager.getInstance().getIntValue(true, "oppo_inflate_array_thread_safe_fix", 31744, 0));
    }
}
