package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Field;
import java.util.Map;

/* renamed from: X.0HHD, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HHD implements Application.ActivityLifecycleCallbacks {
    public static boolean c;
    public static final WeakHandler d;
    public C0HHH a;
    public final C0HHE b = new Runnable() { // from class: X.0HHE
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            if (C0HHD.c) {
                C0HHD.c = false;
                C0HHH c0hhh = this.a.a;
                if (c0hhh != null) {
                    c0hhh.getClass();
                }
            }
        }
    };

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    static {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new WeakHandler.IHandler() { // from class: X.0HHG
            @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
            public final void handleMsg(Message message) {
            }
        });
        QmiHandler.setName2(weakHandler, "LifeCycleMonitor_<clinit>_sHandler");
        d = weakHandler;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0HHE] */
    public C0HHD() {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread");
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("currentActivityThread", new Class[0]), null, new Object[0]);
            Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mActivities");
            declaredField.setAccessible(true);
            Map map = (Map) declaredField.get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
            if (map != null) {
                for (Object obj : map.values()) {
                    Class<?> cls = obj.getClass();
                    Field declaredField2 = cls.getDeclaredField("paused");
                    declaredField2.setAccessible(true);
                    if (!declaredField2.getBoolean(obj)) {
                        Field declaredField3 = cls.getDeclaredField("activity");
                        declaredField3.setAccessible(true);
                        if (((Activity) declaredField3.get(obj)) != null) {
                            c = true;
                            return;
                        }
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.ok3.im.httpdns.uti.LifeCycleMonitor", "gac", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        if (c) {
            d.postDelayed(this.b, 30000L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        if (!c) {
            c = true;
            if (this.a != null) {
                C1A3U c1a3uLJ = C1A3U.LJ();
                c1a3uLJ.getClass();
                Message messageObtain = Message.obtain();
                messageObtain.obj = c1a3uLJ;
                messageObtain.what = 7;
                C1A3U.v.sendMessage(messageObtain);
            }
        }
        QmiHandler.removeCallbacks2(d, this.b);
    }
}
