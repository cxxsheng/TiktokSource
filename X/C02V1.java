package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.JavaCalls;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02V1, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02V1 {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZ() throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread").getDeclaredField("sCurrentActivityThread");
            declaredField.setAccessible(true);
            return (Map) JavaCalls.getField(declaredField.get(null), "mActivities");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.h.SrpRecycleOptUtils", "pre2", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static void LIZIZ(Activity activity, Map map) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (map == null) {
            return;
        }
        try {
            for (Object obj : map.values()) {
                if (JavaCalls.getField(obj, "activity") == activity) {
                    JavaCalls.setField(obj, "state", null);
                }
            }
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.h.SrpRecycleOptUtils", "pro14", "java/lang/RuntimeException", ProfileManager.VERSION);
        }
    }
}
