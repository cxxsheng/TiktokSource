package X;

import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.route_monitor.impl.route_out.ProxyInvoker;
import com.ss.android.ugc.route_monitor.utils.Logger;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02V3, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02V3 {
    public static final AtomicBoolean LIZ = new AtomicBoolean();

    public static void LIZ() {
        String message;
        Object obj;
        AtomicBoolean atomicBoolean = LIZ;
        if (atomicBoolean.get()) {
            return;
        }
        boolean z = false;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i > 25 || (i == 25 && Build.VERSION.PREVIEW_SDK_INT > 0)) {
                obj = new C623702Oq((Class<?>) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityManager")).LIZLLL("IActivityManagerSingleton", new Class[0]).LIZ;
                Intrinsics.checkExpressionValueIsNotNull(obj, "Reflect.on(activityManag…yManagerSingleton\").get()");
            } else {
                obj = new C623702Oq((Class<?>) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityManagerNative")).LIZLLL("gDefault", new Class[0]).LIZ;
                Intrinsics.checkExpressionValueIsNotNull(obj, "Reflect.on(activityManag…).field(\"gDefault\").get()");
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.im.route_out.hoo2", "dohoams", "java/lang/Throwable", ProfileManager.VERSION);
            message = th.getMessage();
            if (message == null) {
                message = "";
            }
            Logger.LIZJ.LIZ(th);
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.util.Singleton").isInstance(obj)) {
            Object obj2 = new C623702Oq(obj).LIZLLL("mInstance", new Class[0]).LIZ;
            if (obj2 == null && (obj2 = new C623702Oq(obj).LIZIZ().LIZ) == null) {
                message = "got mInstance is null";
            } else {
                new C623702Oq(obj).LJII(C621802Nx.LIZ(obj2, new ProxyInvoker(obj2)));
                Logger.LIZJ.i("HookActivityManager", "Hook proxy gDefault success.");
                z = true;
                atomicBoolean.set(z);
            }
        } else {
            message = "gDefault is not instance of android.util.Singleton";
        }
        Logger.LIZJ.w("HookActivityManager", "Hook proxy ${gDefault} failed!!!, msg = ".concat(message));
        atomicBoolean.set(z);
    }
}
