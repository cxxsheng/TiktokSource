package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14u5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20454614u5 implements InterfaceC1733960v79, Application.ActivityLifecycleCallbacks, ByteXGenericLifecycleObserver {
    public static InterfaceC20454714u6 b;
    public static boolean e;
    public static final C20454614u5 a = new C20454614u5();
    public static final List<WeakReference<C204915150c>> c = new ArrayList();
    public static final Map<Activity, List<WeakReference<C204915150c>>> d = new HashMap();

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        InterfaceC204916150d interfaceC204916150d;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Map<Activity, List<WeakReference<C204915150c>>> map = d;
        if (((HashMap) map).containsKey(activity)) {
            List list = (List) ((HashMap) map).remove(activity);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    C204915150c c204915150c = (C204915150c) ((Reference) it.next()).get();
                    if (c204915150c != null && (interfaceC204916150d = c204915150c.a) != null) {
                        interfaceC204916150d.release();
                    }
                }
            }
            if (((HashMap) d).isEmpty()) {
                Application application = activity.getApplication();
                if (application != null) {
                    application.unregisterActivityLifecycleCallbacks(this);
                }
                e = false;
            }
        }
    }

    @Override // X.InterfaceC1733960v79
    public final void LIZ(int i, long j) {
        InterfaceC20454714u6 interfaceC20454714u6 = b;
        if (interfaceC20454714u6 != null) {
            interfaceC20454714u6.LIZ(i, j);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0JZ9] */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.0JZ9] */
    @Override // X.InterfaceC1733960v79
    public final C204915150c LIZIZ(Activity activity, Function2 function2) {
        C204915150c c204915150c;
        Intrinsics.checkNotNullParameter(activity, "activity");
        InterfaceC20454714u6 interfaceC20454714u6 = b;
        if (interfaceC20454714u6 == null) {
            c204915150c = new C204915150c(null, activity, new Function2<Integer, Integer, Unit>(function2) { // from class: X.0JZ9
                public final Function2<Integer, Integer, Unit> a;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.a = function2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Unit invoke(Integer num, Integer num2) {
                    int iIntValue = num.intValue();
                    int iIntValue2 = num2.intValue();
                    Function2<Integer, Integer, Unit> function22 = this.a;
                    if (function22 != null) {
                        function22.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
                    } else {
                        C1420730mxw.LIZ("invoke size change failed, null origin callback");
                    }
                    return Unit.INSTANCE;
                }
            });
            ((ArrayList) c).add(new WeakReference(c204915150c));
        } else {
            c204915150c = new C204915150c(interfaceC20454714u6.LIZIZ(activity, new Function2<Integer, Integer, Unit>(function2) { // from class: X.0JZ9
                public final Function2<Integer, Integer, Unit> a;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.a = function2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Unit invoke(Integer num, Integer num2) {
                    int iIntValue = num.intValue();
                    int iIntValue2 = num2.intValue();
                    Function2<Integer, Integer, Unit> function22 = this.a;
                    if (function22 != null) {
                        function22.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
                    } else {
                        C1420730mxw.LIZ("invoke size change failed, null origin callback");
                    }
                    return Unit.INSTANCE;
                }
            }), activity, new Function2<Integer, Integer, Unit>(function2) { // from class: X.0JZ9
                public final Function2<Integer, Integer, Unit> a;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.a = function2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Unit invoke(Integer num, Integer num2) {
                    int iIntValue = num.intValue();
                    int iIntValue2 = num2.intValue();
                    Function2<Integer, Integer, Unit> function22 = this.a;
                    if (function22 != null) {
                        function22.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
                    } else {
                        C1420730mxw.LIZ("invoke size change failed, null origin callback");
                    }
                    return Unit.INSTANCE;
                }
            });
        }
        HashMap map = (HashMap) d;
        List arrayList = (List) map.get(activity);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        arrayList.add(new WeakReference(c204915150c));
        map.put(activity, arrayList);
        if (!e) {
            Application application = activity.getApplication();
            if (application != null) {
                application.registerActivityLifecycleCallbacks(this);
            }
            e = true;
        }
        return c204915150c;
    }
}
