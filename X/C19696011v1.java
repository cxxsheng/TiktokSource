package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11v1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19696011v1 implements InterfaceC19696511v6, InterfaceC19697211vD {
    public final ArrayList<InterfaceC19696511v6> a = new ArrayList<>();
    public final HashMap<String, C19695911v0> b = new HashMap<>();
    public final AtomicBoolean c = new AtomicBoolean(false);
    public final WeakHashMap<Activity, Boolean> d = new WeakHashMap<>();

    @Override // X.InterfaceC19697211vD
    public final void LIZIZ() {
        if (this.b.size() <= 0) {
            return;
        }
        boolean z = !C11TX.LIZ();
        Iterator<Map.Entry<String, C19695911v0>> it = this.b.entrySet().iterator();
        while (it.hasNext()) {
            C19695911v0 value = it.next().getValue();
            if (z) {
                if (value.LIZIZ > 0 && value.LJ <= 0) {
                    value.LJ = System.currentTimeMillis();
                }
            } else if (value.LJ > 0) {
                value.LJFF += System.currentTimeMillis() - value.LJ;
                value.LJ = 0L;
            }
        }
    }

    @Override // X.InterfaceC19696511v6
    public final void LIZ(Object page) {
        Intrinsics.checkNotNullParameter(page, "page");
        String strValueOf = String.valueOf(page.hashCode());
        C19695911v0 c19695911v0 = this.b.get(strValueOf);
        if (c19695911v0 == null) {
            return;
        }
        if (c19695911v0.LIZ.get() == null) {
            this.b.remove(strValueOf);
        }
        LIZLLL(this, page, false, false, true, 6);
    }

    @Override // X.InterfaceC19696511v6
    public final void LIZJ(Object page) {
        Intrinsics.checkNotNullParameter(page, "page");
        LIZLLL(this, page, false, true, false, 10);
        String strValueOf = String.valueOf(page.hashCode());
        C19695911v0 c19695911v0 = this.b.get(strValueOf);
        if (c19695911v0 == null) {
            return;
        }
        View view = c19695911v0.LIZ.get();
        if (view != null) {
            C19696311v4.LIZ(view, false);
            if (!c19695911v0.LJI) {
                c19695911v0.LIZLLL.LIZIZ(view);
                c19695911v0.LJI = true;
            }
            if (c19695911v0.LIZIZ <= 0) {
                c19695911v0.LIZIZ = System.currentTimeMillis();
                return;
            }
            return;
        }
        this.b.remove(strValueOf);
    }

    @Override // X.InterfaceC19696511v6
    public final void onPageDestroy(Object page) {
        Intrinsics.checkNotNullParameter(page, "page");
        String strValueOf = String.valueOf(page.hashCode());
        C19695911v0 c19695911v0 = this.b.get(strValueOf);
        if (c19695911v0 == null) {
            return;
        }
        View view = c19695911v0.LIZ.get();
        if (view != null) {
            C19696311v4.LIZ(view, true);
            if (c19695911v0.LIZIZ > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = c19695911v0.LJFF;
                long j2 = c19695911v0.LJ;
                if (j2 > 0) {
                    j = jCurrentTimeMillis - j2;
                }
                c19695911v0.LIZJ = (jCurrentTimeMillis - c19695911v0.LIZIZ) - j;
            }
            c19695911v0.LIZLLL.LIZ(c19695911v0.LIZJ / 1000.0f, view);
        }
        this.b.remove(strValueOf);
        LIZLLL(this, page, true, false, false, 12);
    }

    public final void LJ(Object obj) {
        FragmentActivity activity;
        Application application;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        if (obj instanceof Activity) {
            if (this.c.compareAndSet(false, true)) {
                ((Activity) obj).getApplication().registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks(this, this) { // from class: X.11v2
                    public final InterfaceC19696511v6 a;
                    public final InterfaceC19697211vD b;
                    public int c;
                    public boolean d;

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivitySaveInstanceState(Activity activity2, Bundle outState) {
                        Intrinsics.checkNotNullParameter(activity2, "activity");
                        Intrinsics.checkNotNullParameter(outState, "outState");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityDestroyed(Activity activity2) {
                        Intrinsics.checkNotNullParameter(activity2, "activity");
                        this.a.onPageDestroy(activity2);
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityPaused(Activity activity2) {
                        Intrinsics.checkNotNullParameter(activity2, "activity");
                        this.a.LIZ(activity2);
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityResumed(Activity activity2) {
                        Intrinsics.checkNotNullParameter(activity2, "activity");
                        this.a.LIZJ(activity2);
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityStarted(Activity activity2) {
                        Intrinsics.checkNotNullParameter(activity2, "activity");
                        int i = this.c + 1;
                        this.c = i;
                        if (!this.d && i > 0) {
                            this.d = true;
                            InterfaceC19697211vD interfaceC19697211vD = this.b;
                            if (interfaceC19697211vD != null) {
                                activity2.getApplicationContext();
                                interfaceC19697211vD.LIZIZ();
                            }
                        }
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityStopped(Activity activity2) {
                        Intrinsics.checkNotNullParameter(activity2, "activity");
                        int i = this.c - 1;
                        this.c = i;
                        if (this.d && i <= 0) {
                            this.d = false;
                            InterfaceC19697211vD interfaceC19697211vD = this.b;
                            if (interfaceC19697211vD != null) {
                                activity2.getApplicationContext();
                                interfaceC19697211vD.LIZIZ();
                            }
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(this, "pageLifeCycle");
                        this.a = this;
                        this.b = this;
                        this.c = 1;
                        this.d = true;
                        boolean zLIZ = C11TX.LIZ();
                        this.d = zLIZ;
                        this.c = zLIZ ? 1 : 0;
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityCreated(Activity activity2, Bundle bundle) {
                        FragmentActivity fragmentActivity2;
                        FragmentManager supportFragmentManager2;
                        Intrinsics.checkNotNullParameter(activity2, "activity");
                        if ((activity2 instanceof FragmentActivity) && (fragmentActivity2 = (FragmentActivity) activity2) != null && (supportFragmentManager2 = fragmentActivity2.getSupportFragmentManager()) != null) {
                            supportFragmentManager2.registerFragmentLifecycleCallbacks(new C19696211v3(this.a), true);
                        }
                    }
                });
            }
            Boolean bool = this.d.get(obj);
            Boolean bool2 = Boolean.TRUE;
            if (!Intrinsics.areEqual(bool, bool2)) {
                if ((obj instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) obj) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                    supportFragmentManager.registerFragmentLifecycleCallbacks(new C19696211v3(this), true);
                }
                this.d.put(obj, bool2);
                return;
            }
            return;
        }
        if (!(obj instanceof Fragment)) {
            return;
        }
        if (this.c.compareAndSet(false, true) && (activity = ((Fragment) obj).getActivity()) != null && (application = activity.getApplication()) != null) {
            application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks(this, this) { // from class: X.11v2
                public final InterfaceC19696511v6 a;
                public final InterfaceC19697211vD b;
                public int c;
                public boolean d;

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivitySaveInstanceState(Activity activity2, Bundle outState) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                    Intrinsics.checkNotNullParameter(outState, "outState");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity2) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                    this.a.onPageDestroy(activity2);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity2) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                    this.a.LIZ(activity2);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(Activity activity2) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                    this.a.LIZJ(activity2);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStarted(Activity activity2) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                    int i = this.c + 1;
                    this.c = i;
                    if (!this.d && i > 0) {
                        this.d = true;
                        InterfaceC19697211vD interfaceC19697211vD = this.b;
                        if (interfaceC19697211vD != null) {
                            activity2.getApplicationContext();
                            interfaceC19697211vD.LIZIZ();
                        }
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStopped(Activity activity2) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                    int i = this.c - 1;
                    this.c = i;
                    if (this.d && i <= 0) {
                        this.d = false;
                        InterfaceC19697211vD interfaceC19697211vD = this.b;
                        if (interfaceC19697211vD != null) {
                            activity2.getApplicationContext();
                            interfaceC19697211vD.LIZIZ();
                        }
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(this, "pageLifeCycle");
                    this.a = this;
                    this.b = this;
                    this.c = 1;
                    this.d = true;
                    boolean zLIZ = C11TX.LIZ();
                    this.d = zLIZ;
                    this.c = zLIZ ? 1 : 0;
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity2, Bundle bundle) {
                    FragmentActivity fragmentActivity2;
                    FragmentManager supportFragmentManager2;
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                    if ((activity2 instanceof FragmentActivity) && (fragmentActivity2 = (FragmentActivity) activity2) != null && (supportFragmentManager2 = fragmentActivity2.getSupportFragmentManager()) != null) {
                        supportFragmentManager2.registerFragmentLifecycleCallbacks(new C19696211v3(this.a), true);
                    }
                }
            });
        }
        FragmentActivity activity2 = ((Fragment) obj).getActivity();
        if (activity2 == null) {
            return;
        }
        Boolean bool3 = this.d.get(activity2);
        Boolean bool4 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool3, bool4)) {
            return;
        }
        FragmentManager supportFragmentManager2 = activity2.getSupportFragmentManager();
        if (supportFragmentManager2 != null) {
            supportFragmentManager2.registerFragmentLifecycleCallbacks(new C19696211v3(this), true);
        }
        this.d.put(activity2, bool4);
    }

    public static void LIZLLL(C19696011v1 c19696011v1, Object obj, boolean z, boolean z2, boolean z3, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 8) != 0) {
            z3 = false;
        }
        c19696011v1.getClass();
        Iterator it = new ArrayList(c19696011v1.a).iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC19696511v6 interfaceC19696511v6 = (InterfaceC19696511v6) it.next();
            if (z) {
                interfaceC19696511v6.onPageDestroy(obj);
            } else if (z2) {
                interfaceC19696511v6.LIZJ(obj);
            } else if (z3) {
                interfaceC19696511v6.LIZ(obj);
            }
        }
    }
}
