package X;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.oscar.spear.exception.SpearLoadException;
import com.bytedance.oscar.spear.exception.SpearOfException;
import com.bytedance.oscar.spear.exception.SpearRegisterException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Callable;

/* renamed from: X.0Xdx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C857660Xdx {
    public static final HashMap<String, ArrayList<Object>> LIZ = new HashMap<>();
    public static final HashMap<String, ArrayList<Object>> LIZIZ = new HashMap<>();
    public static boolean LIZJ = false;
    public static volatile boolean LIZLLL = true;
    public static volatile C857670Xdy LJ = null;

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
        SpearLoadException spearLoadException;
        boolean z2;
        long jElapsedRealtime;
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
                        spearLoadException = null;
                        while (it.hasNext()) {
                            Object next = it.next();
                            try {
                                if (LIZJ) {
                                    jElapsedRealtime = SystemClock.elapsedRealtime();
                                } else {
                                    jElapsedRealtime = 0;
                                }
                                Object objCall = ((Callable) next).call();
                                if (LIZJ) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(objCall.getClass().getName());
                                    sb.append(" init cost: ");
                                    sb.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
                                    sb.append("ms");
                                    LLog.LIZIZ("SpearServiceLoader", StringBuilderCache.release(sb), new Object[0]);
                                }
                                if (arrayList.add(objCall)) {
                                    z3 = true;
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.os.spear.SpearServiceLoader", "ofAll", "java/lang/Throwable", ProfileManager.VERSION);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("load impl of ");
                                sb2.append(name);
                                sb2.append(" fail:");
                                spearLoadException = new SpearLoadException(name, StringBuilderCache.release(sb2), th);
                            }
                        }
                        if (z3) {
                            LIZIZ.put(name, arrayList);
                        } else {
                            spearLoadException = new SpearLoadException(name, "zero impl was register to ServiceLoader, make sure there is at least one instance mark @SpearService or @SpearNoop");
                            LIZIZ.put(name, arrayList);
                        }
                    } else {
                        arrayList = null;
                    }
                } else {
                    spearLoadException = null;
                }
                if (spearLoadException != null && LJ != null) {
                    throw spearLoadException;
                }
            }
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if (LJ == null) {
                return null;
            }
            String name2 = cls.getName();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("can't get impl of ");
            sb3.append(name2);
            sb3.append(", make sure there is at least one instance mark @SpearService or @SpearNoop");
            throw new SpearOfException(name2, StringBuilderCache.release(sb3));
        }
        if (arrayList.size() > 1) {
            return (T) arrayList.get(1);
        }
        return (T) arrayList.get(0);
    }

    public static <T> void LIZ(String str, ArrayList<Object> arrayList, Callable<? extends T> callable, Callable<? extends T>... callableArr) {
        if (arrayList.contains(callable)) {
            if (LJ == null) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Noop impl Factory ");
            sb.append(callable);
            sb.append(" already exists");
            throw new SpearRegisterException(str, StringBuilderCache.release(sb));
        }
        arrayList.add(0, callable);
        for (Callable<? extends T> callable2 : callableArr) {
            if (callable2 != null) {
                if (arrayList.contains(callable2)) {
                    if (LJ == null) {
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Impl Factory ");
                    sb2.append(callable2);
                    sb2.append(" already exists");
                    throw new SpearRegisterException(str, StringBuilderCache.release(sb2));
                }
                arrayList.add(callable2);
            }
        }
    }
}
