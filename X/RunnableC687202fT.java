package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* renamed from: X.02fT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC687202fT implements Application.ActivityLifecycleCallbacks, Runnable {
    public static final Object s = new Object();

    /* renamed from: t, reason: collision with root package name */
    public static final Object f1146t = new Object();
    public static final C687102fS u = new C687102fS();
    public CallbackRunnable _d_p;
    public final WeakHashMap<Activity, Object> a = new WeakHashMap<>();
    public final WeakHashMap<Activity, Object> b = new WeakHashMap<>();
    public final WeakHashMap<Activity, Object> c = new WeakHashMap<>();
    public Activity d;
    public final TransmitHandler e;
    public int f;
    public boolean g;
    public long h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Set<String> f1147m;
    public Map<String, C687102fS> n;
    public final WeakHashMap<Class<? extends Activity>, Object> o;
    public final WeakHashMap<Class<? extends Activity>, C687102fS> p;
    public C687102fS q;
    public C687102fS r;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    public RunnableC687202fT() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PauseDrawMonitor_<init>_handler");
        this.e = transmitHandler;
        this.f1147m = Collections.emptySet();
        this.n = Collections.emptyMap();
        this.o = new WeakHashMap<>();
        this.p = new WeakHashMap<>();
        C687102fS c687102fS = u;
        this.q = c687102fS;
        this.r = c687102fS;
    }

    public final void LIZ() {
        if (Math.min(LIZJ(this.d).LIZJ(), 10000) > 0 && !this.a.isEmpty()) {
            if (!this.j) {
                int iMin = Math.min(LIZJ(this.d).LIZJ(), 10000);
                this.j = true;
                this.e.postDelayed(new RunnableC687502fW(this), iMin);
                return;
            }
            return;
        }
        if (!this.j) {
            return;
        }
        this.j = false;
        QmiHandler.removeCallbacks2(this.e, new RunnableC687502fW(this));
        QmiHandler.removeCallbacks2(this.e, new RunnableC687602fX(this));
        if (!this.i) {
            return;
        }
        this.i = false;
        Iterator<Activity> it = this.a.keySet().iterator();
        while (it.hasNext()) {
            C688602fh.LJII(it.next());
        }
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.g = false;
        Activity activity = this.d;
        if (activity != null && LIZLLL(activity, false)) {
            for (Activity activity2 : this.c.keySet()) {
                if (LIZLLL(activity2, true)) {
                    LJII(activity2, false);
                }
            }
            return;
        }
        for (Activity activity3 : this.c.keySet()) {
            if (LIZLLL(activity3, true)) {
                LJIIIZ(activity3);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        C688602fh.LIZIZ(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.c.remove(activity);
        LJII(activity, true);
    }

    public final int LIZIZ(Activity activity) {
        int iLIZIZ = LIZJ(activity).LIZIZ();
        if (iLIZIZ < 0) {
            iLIZIZ = this.f;
        }
        return Math.min(iLIZIZ, 10000);
    }

    public final void LJIIIZ(Activity activity) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (this.a.remove(activity) != null && !this.i) {
            C688602fh.LJIIIIZZ(activity);
        }
        if (this.b.remove(activity) != null) {
            C688602fh.LJIIIIZZ(activity);
        }
        LIZ();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPreStarted(Activity activity) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        super.onActivityPreStarted(activity);
        LJIIIZ(activity);
        this.c.put(activity, s);
        C687102fS c687102fS = this.q;
        if (c687102fS == u) {
            c687102fS = this.r;
        }
        if (c687102fS.LIZJ() > 0) {
            LJIIIIZZ(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.c.remove(activity);
        this.d = activity;
        this.r = this.q;
        this.q = LIZJ(activity);
        LIZ();
        if (activity != null) {
            LJIIIIZZ(activity);
        }
        LJIIIZ(activity);
    }

    public static void LJFF(RunnableC687202fT runnableC687202fT) {
        if (runnableC687202fT.i) {
            runnableC687202fT.i = false;
            Iterator<Activity> it = runnableC687202fT.a.keySet().iterator();
            while (it.hasNext()) {
                C688602fh.LJII(it.next());
            }
            runnableC687202fT.e.postDelayed(new RunnableC687502fW(runnableC687202fT), Math.min(runnableC687202fT.LIZJ(runnableC687202fT.d).LIZJ(), 10000));
        }
    }

    public static void LJI(RunnableC687202fT runnableC687202fT) {
        if (!runnableC687202fT.i) {
            runnableC687202fT.i = true;
            Iterator<Activity> it = runnableC687202fT.a.keySet().iterator();
            while (it.hasNext()) {
                C688602fh.LJIIIIZZ(it.next());
            }
            runnableC687202fT.e.postDelayed(new RunnableC687602fX(runnableC687202fT), 20L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C687102fS LIZJ(Activity activity) {
        if (activity == null) {
            return u;
        }
        Class<?> cls = activity.getClass();
        C687102fS c687102fS = this.p.get(cls);
        if (c687102fS == null) {
            c687102fS = this.n.get(cls.getName());
            if (c687102fS == null) {
                c687102fS = u;
            }
            this.p.put(cls, c687102fS);
        }
        return c687102fS;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        if (activity == this.d) {
            this.d = null;
            this.r = this.q;
            this.q = LIZJ(null);
            LIZ();
        }
        if (!activity.isFinishing()) {
            this.c.put(activity, s);
        }
    }

    public final void LJIIIIZZ(Activity activity) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (this.c.isEmpty()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!this.g) {
            int iLIZIZ = LIZIZ(activity);
            this.h = jCurrentTimeMillis;
            if (iLIZIZ == 0) {
                run();
                return;
            } else {
                this.g = true;
                this.e.postDelayed(this, LIZIZ(activity));
                return;
            }
        }
        if (jCurrentTimeMillis - this.h <= LIZIZ(activity) / 2) {
            return;
        }
        this.h = jCurrentTimeMillis;
        QmiHandler.removeCallbacks2(this.e, this);
        this.e.postDelayed(this, LIZIZ(activity));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZLLL(Activity activity, boolean z) {
        if (z) {
            Class<?> cls = activity.getClass();
            Object obj = this.o.get(cls);
            Object obj2 = s;
            if (obj == null) {
                if (this.f1147m.contains(cls.getName())) {
                    obj = obj2;
                } else {
                    obj = f1146t;
                }
                this.o.put(cls, obj);
            }
            if (obj == obj2) {
                return true;
            }
            return false;
        }
        if (LIZJ(activity) != u) {
            return true;
        }
        return false;
    }

    public final void LJII(final Activity activity, boolean z) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (activity.isFinishing() || activity.isDestroyed() || !LIZLLL(activity, true)) {
            return;
        }
        Object obj = s;
        if (z) {
            if (this.a.remove(activity) != null) {
                this.b.put(activity, obj);
                if (this.i) {
                    C688602fh.LJII(activity);
                }
                C688602fh.LIZIZ(activity);
            } else if (!this.b.containsKey(activity)) {
                this.b.put(activity, obj);
                C688602fh.LJII(activity);
            }
        } else if (this.b.remove(activity) != null) {
            this.a.put(activity, obj);
            if (this.i) {
                C688602fh.LJIIIIZZ(activity);
            }
        } else if (!this.a.containsKey(activity)) {
            this.a.put(activity, obj);
            if (!this.i) {
                C688602fh.LJII(activity);
            }
        }
        if (this.k) {
            if (this.l) {
                ThreadPoolHelper.getBackgroundExecutor().submit(new Runnable() { // from class: X.02fV
                    @Override // java.lang.Runnable
                    public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                        C688602fh.LJI(activity);
                    }
                });
            } else {
                C688602fh.LJI(activity);
            }
        }
        LIZ();
    }
}
