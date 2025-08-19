package X;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Message;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.INitaMonitor;
import com.bytedance.nita.api.INitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F6T, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F6T extends TransmitHandler {
    public static final int r;
    public static final ConcurrentHashMap<String, HashMap<Integer, SparseArray<List<View>>>> s;

    /* renamed from: t, reason: collision with root package name */
    public static final ConcurrentHashMap<Integer, ArrayList<String>> f4864t;
    public static final ArrayList<String> u;
    public static final HashMap<String, Integer> v;
    public static int w;
    public static final Object x;
    public static final C1F6R y;
    public static final C1F6T z;

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LJIIJJI(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public C1F6T() {
        super(C2305501F6b.LIZIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.1F6R, android.app.Application$ActivityLifecycleCallbacks] */
    static {
        C1F6T c1f6t = new C1F6T();
        QmiHandler.setName2(c1f6t, "MemoryManager_<clinit>");
        z = c1f6t;
        r = 100;
        s = new ConcurrentHashMap<>();
        f4864t = new ConcurrentHashMap<>();
        u = new ArrayList<>();
        v = new HashMap<>();
        w = -1;
        x = new Object();
        ?? r1 = new Application.ActivityLifecycleCallbacks() { // from class: X.1F6R
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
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

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                synchronized (this) {
                    ArrayList<String> arrayListRemove = C1F6T.f4864t.remove(Integer.valueOf(activity.hashCode()));
                    if (arrayListRemove != null) {
                        Iterator<String> it = arrayListRemove.iterator();
                        while (it.hasNext()) {
                            String next = it.next();
                            C1F6T.z.getClass();
                            C1F6T.LJIIJ(activity, next);
                        }
                    }
                    if ((C2305571F6i.LIZ() & 8) != 0) {
                        ConcurrentHashMap<NitaSchdulerType, C1F6S> concurrentHashMap = C934160aJ9.LIZ;
                        C1F6S c1f6s = C934160aJ9.LIZ.get(NitaSchdulerType.IDEL);
                        if (c1f6s != null) {
                            c1f6s.LIZIZ(activity);
                        }
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                if ((C2305571F6i.LIZ() & 8) != 0) {
                    ConcurrentHashMap<Integer, ArrayList<String>> concurrentHashMap = C1F6T.f4864t;
                    if (concurrentHashMap.get(Integer.valueOf(activity.hashCode())) == null) {
                        concurrentHashMap.put(Integer.valueOf(activity.hashCode()), new ArrayList<>());
                        return;
                    }
                    return;
                }
                C1F6T.f4864t.put(Integer.valueOf(activity.hashCode()), new ArrayList<>());
            }
        };
        y = r1;
        Nita.INSTANCE.getClass();
        ((Application) Nita.LJI()).registerActivityLifecycleCallbacks(r1);
        ((Application) Nita.LJI()).registerComponentCallbacks(new ComponentCallbacks2() { // from class: X.1F6V
            @Override // android.content.ComponentCallbacks
            public final void onConfigurationChanged(Configuration configuration) {
            }

            @Override // android.content.ComponentCallbacks
            public final void onLowMemory() {
                C1F6T.z.getClass();
                C1F6P.LJ.LIZJ().execute(C1F6U.a);
                C1F6W.LIZ.getClass();
                Nita.INSTANCE.getClass();
                Nita.LJII();
            }

            @Override // android.content.ComponentCallbacks2
            public final void onTrimMemory(int i) {
                C1F6W c1f6w = C1F6W.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLowMemory level ");
                sb.append(i);
                StringBuilderCache.release(sb);
                c1f6w.getClass();
                Nita.INSTANCE.getClass();
                Nita.LJII();
            }
        });
    }

    public static void LJIILIIL(String str) {
        synchronized (x) {
            ArrayList<String> arrayList = u;
            if (arrayList.size() == 5) {
                arrayList.remove(0);
            }
            arrayList.add(str);
        }
    }

    public static int LJIIIZ(String str) {
        int size;
        HashMap<Integer, SparseArray<List<View>>> map = s.get(str);
        if (map == null) {
            return 0;
        }
        synchronized (map) {
            Iterator<Map.Entry<Integer, SparseArray<List<View>>>> it = map.entrySet().iterator();
            size = 0;
            while (it.hasNext()) {
                SparseArray<List<View>> value = it.next().getValue();
                if (value != null) {
                    int size2 = value.size();
                    for (int i = 0; i < size2; i++) {
                        value.keyAt(i);
                        size += value.valueAt(i).size();
                    }
                }
            }
        }
        return size;
    }

    public static void LJIIJJI(Message message) {
        ConcurrentHashMap<String, HashMap<Integer, SparseArray<List<View>>>> concurrentHashMap = s;
        Object obj = message.obj;
        if (obj != null) {
            HashMap<Integer, SparseArray<List<View>>> map = concurrentHashMap.get(obj);
            if (map != null) {
                synchronized (map) {
                    SparseArray<List<View>> sparseArray = map.get(Integer.valueOf(message.arg1));
                    if (sparseArray == null || sparseArray.size() != 0) {
                        C1F6T c1f6t = z;
                        Object obj2 = message.obj;
                        if (obj2 != null) {
                            c1f6t.getClass();
                            int iLJIIIZ = LJIIIZ((String) obj2);
                            if (sparseArray != null) {
                                sparseArray.remove(message.what);
                            }
                            Nita.INSTANCE.getClass();
                            INitaMonitor iNitaMonitorLJIIIZ = Nita.LJIIIZ();
                            if (iNitaMonitorLJIIIZ != null) {
                                Object obj3 = message.obj;
                                if (obj3 != null) {
                                    iNitaMonitorLJIIIZ.logCacheChange((String) obj3, message.what, "clear", iLJIIIZ);
                                } else {
                                    throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                                }
                            }
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                        }
                    }
                }
                return;
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
    }

    public static void LJII(Context context, INitaView iNitaView) {
        if (context instanceof Activity) {
            synchronized (y) {
                int iHashCode = context.hashCode();
                if ((C2305571F6i.LIZ() & 8) != 0) {
                    ConcurrentHashMap<Integer, ArrayList<String>> concurrentHashMap = f4864t;
                    if (concurrentHashMap.get(Integer.valueOf(iHashCode)) == null) {
                        concurrentHashMap.put(Integer.valueOf(iHashCode), new ArrayList<>());
                    }
                }
                ConcurrentHashMap<Integer, ArrayList<String>> concurrentHashMap2 = f4864t;
                ArrayList<String> arrayList = concurrentHashMap2.get(Integer.valueOf(iHashCode));
                if (arrayList != null && arrayList.contains(iNitaView.viewTag())) {
                    return;
                }
                ArrayList<String> arrayList2 = concurrentHashMap2.get(Integer.valueOf(iHashCode));
                if (arrayList2 != null) {
                    arrayList2.add(iNitaView.viewTag());
                }
            }
        }
    }

    public static void LJIIJ(Context context, String str) {
        String name;
        HashMap<Integer, SparseArray<List<View>>> map = s.get(str);
        if (map != null) {
            synchronized (map) {
                map.remove(Integer.valueOf(z.LJIIL(context, str, false)));
            }
        }
        int iLJIIIZ = LJIIIZ(str);
        Nita nita = Nita.INSTANCE;
        nita.getClass();
        INitaMonitor iNitaMonitorLJIIIZ = Nita.LJIIIZ();
        if (iNitaMonitorLJIIIZ != null) {
            iNitaMonitorLJIIIZ.logCacheChange(str, -1, "clear", iLJIIIZ);
        }
        C1F6W c1f6w = C1F6W.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clear ");
        sb.append(str);
        sb.append(" ");
        if (context != null) {
            name = context.getClass().getName();
        } else {
            name = null;
        }
        sb.append(name);
        StringBuilderCache.release(sb);
        c1f6w.getClass();
        nita.getClass();
        Nita.LJII();
    }

    public final int LJIIL(Context context, String str, boolean z2) {
        int iIntValue;
        if (!(context instanceof C12ZZ) && context != null && !z2 && !(context instanceof Application)) {
            return context.hashCode();
        }
        synchronized (this) {
            HashMap<String, Integer> map = v;
            Integer numValueOf = map.get(str);
            if (numValueOf == null) {
                int i = w - 1;
                w = i;
                numValueOf = Integer.valueOf(i);
                map.put(str, numValueOf);
            }
            iIntValue = numValueOf.intValue();
        }
        return iIntValue;
    }

    public final void LJIIIIZZ(View view, INitaView iNitaView, int i) {
        String strViewTag = iNitaView.viewTag();
        ConcurrentHashMap<String, HashMap<Integer, SparseArray<List<View>>>> concurrentHashMap = s;
        HashMap<Integer, SparseArray<List<View>>> map = concurrentHashMap.get(strViewTag);
        if (map == null) {
            synchronized (this) {
                map = new HashMap<>();
                if (view.getContext() instanceof C12ZZ) {
                    int i2 = w - 1;
                    w = i2;
                    v.put(strViewTag, Integer.valueOf(i2));
                    map.put(Integer.valueOf(w), new SparseArray<>());
                } else {
                    map.put(Integer.valueOf(view.getContext().hashCode()), new SparseArray<>());
                }
                concurrentHashMap.put(strViewTag, map);
            }
        }
        Context context = view.getContext();
        Field field = C2305501F6b.LIZ;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        if (!C2305501F6b.LIZ(context)) {
            return;
        }
        synchronized (map) {
            int iLJIIL = z.LJIIL(context, strViewTag, false);
            if (map.get(Integer.valueOf(iLJIIL)) == null) {
                map.put(Integer.valueOf(iLJIIL), new SparseArray<>());
            }
            SparseArray<List<View>> sparseArray = map.get(Integer.valueOf(iLJIIL));
            if (sparseArray != null) {
                if (sparseArray.get(i) == null) {
                    sparseArray.put(i, new ArrayList());
                }
                List<View> list = sparseArray.get(i);
                if (list == null) {
                    Intrinsics.throwNpe();
                }
                list.add(view);
                int iLJIIIZ = LJIIIZ(strViewTag);
                Nita.INSTANCE.getClass();
                INitaMonitor iNitaMonitorLJIIIZ = Nita.LJIIIZ();
                if (iNitaMonitorLJIIIZ != null) {
                    iNitaMonitorLJIIIZ.logCacheChange(strViewTag, i, "add", iLJIIIZ);
                }
            }
        }
    }

    public final View LJI(Context context, int i, boolean z2, String str) {
        List<View> list;
        HashMap<Integer, SparseArray<List<View>>> map = s.get(str);
        synchronized (this) {
            View viewRemove = null;
            if (map == null) {
                return null;
            }
            synchronized (map) {
                SparseArray<List<View>> sparseArray = map.get(Integer.valueOf(z.LJIIL(context, str, z2)));
                if (sparseArray != null) {
                    list = sparseArray.get(i);
                } else {
                    list = null;
                }
                int iLJIIIZ = LJIIIZ(str);
                Nita.INSTANCE.getClass();
                INitaMonitor iNitaMonitorLJIIIZ = Nita.LJIIIZ();
                if (iNitaMonitorLJIIIZ != null) {
                    iNitaMonitorLJIIIZ.logCacheChange(str, i, "require", Math.max(iLJIIIZ - 1, 0));
                }
                if (list != null && list.size() > 0) {
                    viewRemove = list.remove(0);
                }
            }
            return viewRemove;
        }
    }
}
