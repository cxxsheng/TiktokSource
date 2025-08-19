package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.02bW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C662702bW {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static final Object LIZJ = new Object();
    public static List<String> LIZLLL = new ArrayList();

    public static void LIZJ() {
        synchronized (LIZJ) {
            if (!LIZ) {
                return;
            }
            C662402bT.LIZ = Boolean.FALSE;
        }
    }

    public static void LIZLLL() {
        synchronized (LIZJ) {
            if (!LIZ) {
                return;
            }
            C662402bT.LIZ = Boolean.TRUE;
        }
    }

    public static boolean LIZIZ(String str) {
        List<String> list = LIZLLL;
        if (list == null || list.size() == 0 || TextUtils.isEmpty(str) || !LIZLLL.contains(str)) {
            return false;
        }
        return true;
    }

    public static void LIZ(int i, Activity activity, final boolean z, boolean z2) {
        synchronized (LIZJ) {
            if (!LIZ) {
                if (LIZIZ) {
                    LIZ = false;
                    return;
                }
                try {
                    C662402bT.LJ = z2;
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() != Looper.myLooper()) {
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "Kita_enable");
                        transmitHandler.post(new Runnable() { // from class: X.02bU
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C657302ae.LIZIZ();
                                C662102bQ.LIZ();
                            }
                        });
                    } else {
                        C657302ae.LIZIZ();
                        C662102bQ.LIZ();
                    }
                    LIZ = true;
                    C662402bT.LIZ(i);
                    C662402bT.LIZ = Boolean.TRUE;
                    if (z) {
                        new C619600OBv(activity).LIZ();
                    }
                    activity.getApplication().registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.02bX
                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityCreated(Activity activity2, Bundle bundle) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityDestroyed(Activity activity2) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivitySaveInstanceState(Activity activity2, Bundle bundle) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityStarted(Activity activity2) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityStopped(Activity activity2) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityPaused(Activity activity2) {
                            if (C662702bW.LIZIZ(activity2.getComponentName().getClassName())) {
                                C662702bW.LIZLLL();
                            }
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityResumed(Activity activity2) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
                            if (z) {
                                new C619600OBv(activity2).LIZ();
                            }
                            if (C662702bW.LIZIZ(activity2.getComponentName().getClassName())) {
                                C662702bW.LIZJ();
                            }
                        }
                    });
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.kit.Kita", "ena", "java/lang/Exception", ProfileManager.VERSION);
                }
                return;
            }
            C662402bT.LIZ = Boolean.TRUE;
        }
    }
}
