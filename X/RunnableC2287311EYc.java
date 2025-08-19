package X;

import com.ss.android.ugc.aweme.experiment.MultiPoolOpt;
import com.ss.android.ugc.aweme.experiment.MultiPoolRecycleBlackList;
import com.ss.android.ugc.aweme.experiment.MultiPoolRecycleLogSwitch;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Lazy;

/* renamed from: X.1EYc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class RunnableC2287311EYc implements Runnable {
    public CallbackRunnable _d_p;
    public final String a;
    public final WeakReference<C2287301EYb> b;
    public boolean c;
    public boolean d;
    public long e;
    public int f;
    public boolean g;
    public boolean h;

    public final void LIZ() {
        long j;
        C01QT c01qt;
        C01QT c01qt2;
        if (!this.g) {
            boolean z = true;
            this.g = true;
            Lazy lazy = MultiPoolOpt.LIZ;
            String str = this.a;
            int i = 0;
            if (str == null || (!MultiPoolOpt.LIZ().containsKey(str) && !MultiPoolOpt.LIZ().containsKey("all"))) {
                z = false;
            }
            this.d = z;
            String str2 = this.a;
            if (str2 != null && ((c01qt2 = (C01QT) MultiPoolOpt.LIZ().get(str2)) != null || (c01qt2 = (C01QT) MultiPoolOpt.LIZ().get("all")) != null)) {
                j = c01qt2.LIZ;
            } else {
                j = 2000;
            }
            this.e = j;
            String str3 = this.a;
            if (str3 != null && ((c01qt = (C01QT) MultiPoolOpt.LIZ().get(str3)) != null || (c01qt = (C01QT) MultiPoolOpt.LIZ().get("all")) != null)) {
                i = c01qt.LIZIZ;
            }
            this.f = i;
            C2287301EYb.LJIIL = ((Boolean) MultiPoolRecycleLogSwitch.LIZ.getValue()).booleanValue();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinkedList<Object> linkedList;
        HashSet<Integer> hashSet;
        int i;
        C2287301EYb c2287301EYb = this.b.get();
        if (c2287301EYb != null) {
            boolean z = false;
            for (int i2 = 0; i2 < c2287301EYb.LIZIZ.length; i2++) {
                if (MultiPoolRecycleBlackList.LIZ(i2) && (linkedList = c2287301EYb.LIZIZ[i2]) != null && !linkedList.isEmpty()) {
                    if (C2287301EYb.LIZLLL(i2)) {
                        hashSet = c2287301EYb.LIZLLL.get(i2);
                    } else {
                        hashSet = null;
                    }
                    if (C2287301EYb.LIZLLL(i2)) {
                        if (i2 == 0) {
                            i = 3;
                        } else {
                            i = 1;
                        }
                    } else {
                        i = 0;
                    }
                    Iterator<Object> it = linkedList.iterator();
                    while (it.hasNext() && (hashSet == null || hashSet.size() > i)) {
                        Object next = it.next();
                        if (next == null) {
                            it.remove();
                        } else {
                            int i3 = c2287301EYb.LJFF - c2287301EYb.LJII.get(next.hashCode(), 0);
                            RunnableC2287311EYc runnableC2287311EYc = c2287301EYb.LJI;
                            runnableC2287311EYc.LIZ();
                            if (i3 < runnableC2287311EYc.f) {
                                continue;
                            } else if (c2287301EYb.LJ(i2, next, false)) {
                                it.remove();
                                z = true;
                            }
                        }
                    }
                }
            }
            if (z) {
                C978530bSi c978530bSi = C978530bSi.LIZ;
                long j = this.e;
                c978530bSi.getClass();
                C978530bSi.LIZIZ(this, j);
                return;
            }
        }
        this.c = false;
    }

    public RunnableC2287311EYc(C2287301EYb c2287301EYb, String str) {
        this.b = new WeakReference<>(c2287301EYb);
        this.a = str;
    }
}
