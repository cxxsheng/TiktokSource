package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ifQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1255490ifQ implements InterfaceC1255550ifW {
    public static final C1255490ifQ LIZ = new C1255490ifQ();
    public static WeakReference<Activity> LIZIZ;
    public static volatile boolean LIZJ;

    @Override // X.InterfaceC1255550ifW
    public final C1255500ifR LIZ(final Object obj, final Method method, final Object[] objArr) {
        Activity activity;
        String name;
        WeakReference<Activity> weakReference = LIZIZ;
        if (weakReference != null && (activity = weakReference.get()) != null) {
            if (method != null) {
                name = method.getName();
            } else {
                name = null;
            }
            if (Intrinsics.areEqual(name, "finishActivity") && Intrinsics.areEqual(activity, ActivityStack.getTopActivity())) {
                LIZIZ = null;
                MainThreadExecutor.INSTANCE.execute(new Runnable() { // from class: X.01iO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            Method method2 = method;
                            Object obj2 = obj;
                            Object[] objArr2 = objArr;
                            if (objArr2 == null) {
                                objArr2 = new Object[0];
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, obj2, Arrays.copyOf(objArr2, objArr2.length));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dee.bac4.FinishActivityInterceptor$onInterceptInvoke$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(th, "FinishActivityInterceptor");
                        }
                    }
                });
                C1255500ifR c1255500ifR = new C1255500ifR();
                c1255500ifR.LIZ = true;
                c1255500ifR.LIZIZ = Boolean.TRUE;
                return c1255500ifR;
            }
            C1255500ifR c1255500ifR2 = new C1255500ifR();
            c1255500ifR2.LIZ = false;
            c1255500ifR2.LIZIZ = null;
            return c1255500ifR2;
        }
        C1255500ifR c1255500ifR3 = new C1255500ifR();
        c1255500ifR3.LIZ = false;
        c1255500ifR3.LIZIZ = null;
        return c1255500ifR3;
    }
}
