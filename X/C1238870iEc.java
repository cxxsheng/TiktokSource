package X;

import android.util.ArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;

/* renamed from: X.0iEc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1238870iEc {
    public static final ArrayMap<Integer, WeakReference<Runnable>> LIZ = new ArrayMap<>();
    public static long LIZIZ = -1;
    public static Field LIZJ;
    public static Field LIZLLL;

    public static void LIZ() {
        if (LIZJ == null) {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.facebook.fresco.animation.drawable.AnimatedDrawable2");
                if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                    LIZJ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mInvalidateRunnable");
                    LIZLLL = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mFrameScheduler");
                    Field field = LIZJ;
                    if (field != null) {
                        field.setAccessible(true);
                    }
                    Field field2 = LIZLLL;
                    if (field2 != null) {
                        field2.setAccessible(true);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.kit.webp.HookWebp", "in", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
