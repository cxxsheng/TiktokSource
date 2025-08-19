package X;

import android.content.Context;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ThreadPlus;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0HJz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443360HJz {
    public static volatile C443360HJz LIZIZ;
    public final Context LIZ;

    public final void LIZ() {
        Runnable runnable = new Runnable() { // from class: X.0HK0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0HK2 c0hk2LIZIZ = this.a.LIZIZ();
                if (c0hk2LIZIZ != null) {
                    c0hk2LIZIZ.LIZJ();
                }
            }
        };
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            ThreadPlus.submitRunnable(runnable);
        } else {
            runnable.run();
        }
    }

    public final synchronized C0HK2 LIZIZ() {
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        try {
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.a.b.AKeeperImpl");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.ali19.AliveKeeperProxy", "getImpl", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
        return (C0HK2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("inst", new Class[0]), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[0]);
    }

    public C443360HJz(Context context) {
        this.LIZ = context.getApplicationContext();
        C440770HAa.LIZJ();
    }

    public static C443360HJz LIZJ(Context context) {
        if (LIZIZ == null) {
            synchronized (C443360HJz.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C443360HJz(context);
                }
            }
        }
        return LIZIZ;
    }
}
