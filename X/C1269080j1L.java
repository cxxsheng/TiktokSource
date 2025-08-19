package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.GlobalProxyLancet;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KProperty;
import leakcanary.internal.InternalAppWatcher;

/* renamed from: X.0j1L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1269080j1L {
    public static final /* synthetic */ int LIZLLL = 0;
    public final C1269070j1K LIZ = new Application.ActivityLifecycleCallbacks() { // from class: X.0j1K
        public final /* synthetic */ Application.ActivityLifecycleCallbacks a;

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            this.a.onActivityCreated(activity, bundle);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            this.a.onActivityPaused(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            this.a.onActivityResumed(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            this.a.onActivitySaveInstanceState(activity, bundle);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            this.a.onActivityStarted(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            this.a.onActivityStopped(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            if (this.b.LIZJ.invoke().LIZIZ) {
                C1269220j1Z c1269220j1Z = this.b.LIZIZ;
                synchronized (c1269220j1Z) {
                    c1269220j1Z.LJ(activity);
                }
            }
        }

        {
            KProperty[] kPropertyArr = InternalAppWatcher.LIZ;
            Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(Application.ActivityLifecycleCallbacks.class.getClassLoader(), new Class[]{Application.ActivityLifecycleCallbacks.class}, C1269060j1J.a);
            if (objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance != null) {
                this.a = (Application.ActivityLifecycleCallbacks) objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance;
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Application.ActivityLifecycleCallbacks");
        }
    };
    public final C1269220j1Z LIZIZ;
    public final Function0<C1269190j1W> LIZJ;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0j1K] */
    public C1269080j1L(C1269220j1Z c1269220j1Z, Function0 function0) {
        this.LIZIZ = c1269220j1Z;
        this.LIZJ = function0;
    }
}
