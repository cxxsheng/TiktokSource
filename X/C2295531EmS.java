package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EmS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2295531EmS<T> {
    public static final /* synthetic */ int LJFF = 0;
    public final ConcurrentHashMap<Integer, CopyOnWriteArrayList<Future<C2295481EmN<T>>>> LIZ;
    public final ConcurrentHashMap<Integer, Boolean> LIZIZ;
    public final Function4<? super Integer, ? super Integer, ? super Integer, ? super Boolean, Boolean> LIZJ;
    public final ExecutorService LIZLLL;
    public final String LJ;

    public final void LIZJ() {
        Collection<CopyOnWriteArrayList<Future<C2295481EmN<T>>>> collectionValues = this.LIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) it.next();
            Intrinsics.checkNotNull(copyOnWriteArrayList);
            Iterator it2 = copyOnWriteArrayList.iterator();
            while (it2.hasNext()) {
                ((Future) it2.next()).cancel(true);
            }
            copyOnWriteArrayList.clear();
        }
        this.LIZ.clear();
        this.LIZIZ.clear();
    }

    public final CopyOnWriteArrayList<Future<C2295481EmN<T>>> LIZLLL(int i) {
        CopyOnWriteArrayList<Future<C2295481EmN<T>>> copyOnWriteArrayList = this.LIZ.get(Integer.valueOf(i));
        if (copyOnWriteArrayList == null) {
            CopyOnWriteArrayList<Future<C2295481EmN<T>>> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
            this.LIZ.put(Integer.valueOf(i), copyOnWriteArrayList2);
            return copyOnWriteArrayList2;
        }
        return copyOnWriteArrayList;
    }

    public C2295531EmS(C2295631Emc config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = new ConcurrentHashMap<>();
        this.LIZIZ = new ConcurrentHashMap<>();
        this.LIZJ = config.LIZ;
        this.LIZLLL = config.LIZIZ;
        this.LJ = config.LIZJ;
    }

    public final int LJ(int i) {
        CopyOnWriteArrayList<Future<C2295481EmN<T>>> copyOnWriteArrayList = this.LIZ.get(Integer.valueOf(i));
        if (copyOnWriteArrayList == null) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Future<C2295481EmN<T>>> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            Future<C2295481EmN<T>> next = it.next();
            Future<C2295481EmN<T>> future = next;
            if (!future.isCancelled() && !future.isDone()) {
                arrayList.add(next);
            }
        }
        return arrayList.size();
    }

    public final void LIZIZ(int i, Future<C2295481EmN<T>> future) {
        if (future != null) {
            if (!future.isDone() && !future.isCancelled()) {
                future.cancel(true);
            }
            CopyOnWriteArrayList<Future<C2295481EmN<T>>> copyOnWriteArrayListLIZLLL = LIZLLL(i);
            copyOnWriteArrayListLIZLLL.remove(future);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AsyncTaskExecutor clear task ");
            sb.append(i);
            sb.append(", futureCount=");
            sb.append(copyOnWriteArrayListLIZLLL.size());
            StringBuilderCache.release(sb);
        }
    }

    public final Future<C2295481EmN<T>> LIZ(CallableC2295521EmR<T> task, int i, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(task, "task");
        try {
            if (this.LIZLLL.isShutdown()) {
                task.LIZLLL(new RuntimeException("executor is shutdown"));
                return null;
            }
            CopyOnWriteArrayList<Future<C2295481EmN<T>>> copyOnWriteArrayListLIZLLL = LIZLLL(i);
            int size = copyOnWriteArrayListLIZLLL.size();
            int iLJ = LJ(i);
            if (!z && this.LIZJ.invoke(Integer.valueOf(i), Integer.valueOf(size), Integer.valueOf(iLJ), Boolean.valueOf(Intrinsics.areEqual(this.LIZIZ.get(Integer.valueOf(i)), Boolean.TRUE))).booleanValue()) {
                task.LIZLLL(new RuntimeException("task rejected"));
                return null;
            }
            String strValueOf = String.valueOf(i);
            Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
            task.a = strValueOf;
            Future<C2295481EmN<T>> futureSubmit = this.LIZLLL.submit(task);
            if (z2) {
                Intrinsics.checkNotNull(futureSubmit);
                copyOnWriteArrayListLIZLLL.add(new FutureC2295621Emb(futureSubmit));
                return futureSubmit;
            }
            copyOnWriteArrayListLIZLLL.add(futureSubmit);
            return futureSubmit;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.u.a.cac.com.asy.tas.asy4", "apta", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
