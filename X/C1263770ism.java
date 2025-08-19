package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.lightleakcananry.leakcanary.internal.InternalAppWatcher;
import kotlin.Lazy;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0ism, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1263770ism {
    public static C1263770ism LJ;
    public static final C1263810isq LJFF = new Object() { // from class: X.0isq
    };
    public boolean LIZ;
    public final C1263760isl LIZIZ = new Application.ActivityLifecycleCallbacks() { // from class: X.0isl
        public final /* synthetic */ Application.ActivityLifecycleCallbacks a;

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

        {
            Lazy lazy = InternalAppWatcher.LIZ;
            Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(Application.ActivityLifecycleCallbacks.class.getClassLoader(), new Class[]{Application.ActivityLifecycleCallbacks.class}, C1263800isp.a);
            if (objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance != null) {
                this.a = (Application.ActivityLifecycleCallbacks) objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance;
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Application.ActivityLifecycleCallbacks");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            C1263770ism c1263770ism = this.b;
            if (c1263770ism.LIZ && c1263770ism.LIZLLL.invoke().LIZIZ) {
                synchronized (this.b.LIZJ) {
                    r1.LIZLLL--;
                }
                this.b.LIZJ.LIZLLL(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            C1263770ism c1263770ism = this.b;
            if (c1263770ism.LIZ && c1263770ism.LIZLLL.invoke().LIZIZ) {
                C1263630isY c1263630isY = this.b.LIZJ;
                synchronized (c1263630isY) {
                    c1263630isY.LIZLLL++;
                }
            }
        }
    };
    public final C1263630isY LIZJ;
    public final Function0<C1263710isg> LIZLLL;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0isl] */
    public C1263770ism(C1263630isY c1263630isY, Function0 function0) {
        this.LIZJ = c1263630isY;
        this.LIZLLL = function0;
    }
}
