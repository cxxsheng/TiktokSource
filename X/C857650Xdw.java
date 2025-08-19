package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.spear.exception.SpearLoadException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Callable;

/* renamed from: X.0Xdw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C857650Xdw {
    public static final HashMap<String, ArrayList<Object>> LIZ = new HashMap<>();
    public static final HashMap<String, ArrayList<Object>> LIZIZ = new HashMap<>();
    public static boolean LIZJ = false;
    public static volatile boolean LIZLLL = true;

    public static ArrayList<Object> LIZIZ(String str) {
        ArrayList<Object> arrayList;
        if (LIZLLL) {
            HashMap<String, ArrayList<Object>> map = LIZ;
            synchronized (map) {
                arrayList = map.get(str);
            }
            return arrayList;
        }
        return LIZ.get(str);
    }

    public static <T> T LIZJ(Class<T> cls) {
        boolean z;
        boolean z2;
        String name = cls.getName();
        HashMap<String, ArrayList<Object>> map = LIZIZ;
        ArrayList<Object> arrayList = map.get(name);
        if (arrayList == null) {
            synchronized (map) {
                arrayList = map.get(name);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    ArrayList<Object> arrayListLIZIZ = LIZIZ(name);
                    if (arrayListLIZIZ != null && !arrayListLIZIZ.isEmpty()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (!z2) {
                        Iterator<Object> it = arrayListLIZIZ.iterator();
                        boolean z3 = false;
                        while (it.hasNext()) {
                            Object next = it.next();
                            try {
                                if (LIZJ) {
                                    SystemClock.elapsedRealtime();
                                }
                                if (arrayList.add(((Callable) next).call())) {
                                    z3 = true;
                                }
                            } catch (Throwable th) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("load impl of ");
                                sb.append(name);
                                sb.append(" fail:");
                                new SpearLoadException(name, StringBuilderCache.release(sb), th);
                            }
                        }
                        if (z3) {
                            LIZIZ.put(name, arrayList);
                        } else {
                            new SpearLoadException(name, "zero impl was register to ServiceLoader, make sure there is at least one instance mark @SpearService or @SpearNoop");
                            LIZIZ.put(name, arrayList);
                        }
                    } else {
                        arrayList = null;
                    }
                }
            }
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        if (arrayList.size() > 1) {
            return (T) arrayList.get(1);
        }
        return (T) arrayList.get(0);
    }

    public static void LIZ(ArrayList arrayList, Callable callable, Callable... callableArr) {
        if (arrayList.contains(callable)) {
            return;
        }
        arrayList.add(0, callable);
        for (Callable callable2 : callableArr) {
            if (callable2 != null) {
                if (arrayList.contains(callable2)) {
                    return;
                } else {
                    arrayList.add(callable2);
                }
            }
        }
    }
}
