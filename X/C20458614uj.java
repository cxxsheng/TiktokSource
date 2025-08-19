package X;

import com.bytedance.android.livesdkapi.init.LiveInitAssistant;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14uj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20458614uj implements C14Y3 {
    public final HashSet<C20458714uk> LIZ = new HashSet<>();
    public volatile boolean LIZIZ;

    @Override // X.C14Y3
    public final void LJ() {
        this.LIZIZ = true;
        LiveInitAssistant.INSTANCE.getClass();
        LiveInitAssistant.LIZJ();
    }

    @Override // X.C14Y3
    public final void LIZ(C14YB period) {
        Intrinsics.checkNotNullParameter(period, "period");
        HashSet<C20458714uk> hashSet = this.LIZ;
        C20458714uk c20458714uk = new C20458714uk();
        String str = period.LIZ;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c20458714uk.LIZ = str;
        c20458714uk.LIZIZ = System.currentTimeMillis();
        hashSet.add(c20458714uk);
    }

    public final C20458714uk LJI(String str) {
        C20458714uk next;
        Iterator<C20458714uk> it = this.LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.LIZ, str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return next;
    }

    @Override // X.C14Y3
    public final void LIZJ(String taskName) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        LiveInitAssistant.INSTANCE.getClass();
        ConcurrentHashMap<String, String> concurrentHashMap = LiveInitAssistant.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(taskName);
        sb.append("_locked");
        concurrentHashMap.put(StringBuilderCache.release(sb), "true");
    }

    @Override // X.C14Y3
    public final void LIZLLL(C14YB period) {
        Intrinsics.checkNotNullParameter(period, "period");
        C20458714uk c20458714ukLJI = LJI(period.LIZ);
        if (c20458714ukLJI != null) {
            c20458714ukLJI.LJFF = true;
            long j = period.LIZJ;
            if (j != 0) {
                c20458714ukLJI.LIZJ = j;
            } else {
                c20458714ukLJI.LIZJ = System.currentTimeMillis() - c20458714ukLJI.LIZIZ;
            }
        }
    }

    @Override // X.C14Y3
    public final void LJFF(C14Y4 startTask) {
        Intrinsics.checkNotNullParameter(startTask, "startTask");
        if (startTask.LIZ.length() == 0) {
            return;
        }
        C20458714uk c20458714ukLJI = LJI(startTask.LIZLLL);
        if (c20458714ukLJI != null && c20458714ukLJI.LJFF) {
            return;
        }
        startTask.LIZIZ = System.currentTimeMillis();
        if (c20458714ukLJI != null) {
            c20458714ukLJI.LJ.add(startTask);
            c20458714ukLJI.LIZLLL.add(Long.valueOf(startTask.LJ));
        }
    }

    @Override // X.C14Y3
    public final void LIZIZ(C14Y4 endTask) {
        C20458714uk c20458714ukLJI;
        HashSet<C14Y4> hashSet;
        C14Y4 next;
        Intrinsics.checkNotNullParameter(endTask, "endTask");
        if (endTask.LIZ.length() == 0) {
            return;
        }
        C20458714uk c20458714ukLJI2 = LJI(endTask.LIZLLL);
        if ((c20458714ukLJI2 == null || !c20458714ukLJI2.LJFF) && (c20458714ukLJI = LJI(endTask.LIZLLL)) != null && (hashSet = c20458714ukLJI.LJ) != null) {
            Iterator<C14Y4> it = hashSet.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next.LIZ, endTask.LIZ)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C14Y4 c14y4 = next;
            if (c14y4 != null) {
                long j = endTask.LIZJ;
                if (j != 0) {
                    c14y4.LIZJ = j;
                } else {
                    c14y4.LIZJ = System.currentTimeMillis() - c14y4.LIZIZ;
                }
            }
        }
    }
}
