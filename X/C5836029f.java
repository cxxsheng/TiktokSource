package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@ABKey("cache_video_playtime_evaluate_ab")
/* renamed from: X.029f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5836029f {

    @Group(isDefault = true, value = "默认配置")
    public static final C5837029g LIZ;
    public static final C5837029g LIZIZ;

    @JvmStatic
    public static final boolean LIZ() {
        return LIZIZ.LJI();
    }

    static {
        C5837029g c5837029g = new C5837029g();
        LIZ = c5837029g;
        try {
            C5837029g c5837029g2 = (C5837029g) ABManager.getInstance().getValueSafely(true, "cache_video_playtime_evaluate_ab", 31744, C5837029g.class, c5837029g);
            if (c5837029g2 != null) {
                c5837029g = c5837029g2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.CacheVideoPlaytimeEvaluateAB", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            c5837029g = LIZ;
        }
        LIZIZ = c5837029g;
    }
}
