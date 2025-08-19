package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import java.util.Iterator;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02OS, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02OS {
    public static void LIZ(Context context, String str) {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.livesdk.debugtools.floatwindow.DebugToolInstance");
            Object obj = null;
            Object obj2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("INSTANCE").get(null);
            Method[] declaredMethods = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethods();
            Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
            Iterator it = ArraysKt___ArraysJvmKt.asList(declaredMethods).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((Method) next).getName(), str)) {
                    obj = next;
                    break;
                }
            }
            Method method = (Method) obj;
            if (method != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj2, new Object[]{context});
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.liv1.j.met.lin42", "inv1detoomet5", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" error: ");
            sb.append(th);
            ALogger.d("DebugToolInstance", StringBuilderCache.release(sb));
        }
    }
}
