package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* renamed from: X.1F2O, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F2O {
    public final HashMap<String, ArrayList<Function1<Activity, Unit>>> LIZ = new HashMap<>();
    public final ArrayList<Function1<Activity, Boolean>> LIZIZ = new ArrayList<>();
    public final C1F2P LIZJ;

    public final void LIZIZ(Function1 function1) {
        if (!this.LIZIZ.contains(function1)) {
            this.LIZIZ.add(function1);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1F2P] */
    public C1F2O(final C1F2Q c1f2q) {
        this.LIZJ = new Application.ActivityLifecycleCallbacks() { // from class: X.1F2P
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                C1F2Q c1f2q2 = c1f2q;
                if (c1f2q2 == null || c1f2q2.filter(activity)) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<Function1<Activity, Boolean>> it = this.a.LIZIZ.iterator();
                    while (it.hasNext()) {
                        Function1<Activity, Boolean> next = it.next();
                        if (next.invoke(activity).booleanValue()) {
                            arrayList.add(next);
                        }
                    }
                    this.a.LIZIZ.removeAll(CollectionsKt___CollectionsKt.toSet(arrayList));
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                ArrayList<Function1<Activity, Unit>> arrayList;
                C1F2Q c1f2q2 = c1f2q;
                if ((c1f2q2 == null || c1f2q2.filter(activity)) && (arrayList = this.a.LIZ.get("onActivityPaused")) != null) {
                    Iterator<Function1<Activity, Unit>> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().invoke(activity);
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                ArrayList<Function1<Activity, Unit>> arrayList;
                C1F2Q c1f2q2 = c1f2q;
                if ((c1f2q2 == null || c1f2q2.filter(activity)) && (arrayList = this.a.LIZ.get("onActivityResumed")) != null) {
                    Iterator<Function1<Activity, Unit>> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().invoke(activity);
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                ArrayList<Function1<Activity, Unit>> arrayList;
                C1F2Q c1f2q2 = c1f2q;
                if ((c1f2q2 == null || c1f2q2.filter(activity)) && (arrayList = this.a.LIZ.get("onActivityStarted")) != null) {
                    Iterator<Function1<Activity, Unit>> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().invoke(activity);
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                ArrayList<Function1<Activity, Unit>> arrayList;
                C1F2Q c1f2q2 = c1f2q;
                if ((c1f2q2 == null || c1f2q2.filter(activity)) && (arrayList = this.a.LIZ.get("onActivityStopped")) != null) {
                    Iterator<Function1<Activity, Unit>> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().invoke(activity);
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                ArrayList<Function1<Activity, Unit>> arrayList;
                C1F2Q c1f2q2 = c1f2q;
                if ((c1f2q2 == null || c1f2q2.filter(activity)) && (arrayList = this.a.LIZ.get("onActivityCreated")) != null) {
                    Iterator<Function1<Activity, Unit>> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().invoke(activity);
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                ArrayList<Function1<Activity, Unit>> arrayList;
                C1F2Q c1f2q2 = c1f2q;
                if ((c1f2q2 == null || c1f2q2.filter(activity)) && (arrayList = this.a.LIZ.get("onActivitySaveInstanceState")) != null) {
                    Iterator<Function1<Activity, Unit>> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().invoke(activity);
                    }
                }
            }
        };
    }

    public final void LIZ(Function1 function1) {
        HashMap<String, ArrayList<Function1<Activity, Unit>>> map = this.LIZ;
        ArrayList<Function1<Activity, Unit>> arrayList = map.get("onActivityCreated");
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            map.put("onActivityCreated", arrayList);
        }
        arrayList.add(function1);
    }
}
