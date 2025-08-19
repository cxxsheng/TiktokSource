package X;

import Y.ARunnableS180S0200000_49;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import com.bytedance.common.jato.view.ViewInfo;
import com.bytedance.common.jato.view.ViewInfoManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.MultiPoolRecycleBlackList;
import com.ss.android.ugc.aweme.experiment.MultiPoolRecycleReportTag;
import com.ss.android.ugc.aweme.experiment.MultiPoolTestLeak;
import com.ss.android.ugc.aweme.experiment.ViewHolderBootPreloadExp;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;

/* renamed from: X.1EYb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2287301EYb {
    public static boolean LJIIL;
    public final String LIZ;
    public final LinkedList<Object>[] LIZIZ;
    public InterfaceC2287331EYe LJ;
    public final RunnableC2287311EYc LJI;
    public Object LJIIIIZZ;
    public final SparseArray<LinkedList<WeakReference>> LIZJ = new SparseArray<>();
    public final SparseArray<HashSet<Integer>> LIZLLL = new SparseArray<>();
    public int LJFF = 0;
    public final SparseIntArray LJII = new SparseIntArray();
    public int LJIIIZ = -1;
    public final SparseArray<List<View>> LJIIJ = new SparseArray<>();
    public final SparseArray<LinkedList<View>> LJIIJJI = new SparseArray<>();

    public static boolean LIZLLL(int i) {
        return i == 0 || i == 2 || i == 3 || i == 81;
    }

    public final void LIZIZ() {
        Object obj;
        if (!LJIIL) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" --");
        sb.append(this.LIZ);
        sb.append(hashCode());
        sb.append("-- pool mScrapItem[");
        new StringBuilder(StringBuilderCache.release(sb));
        int i = 0;
        while (true) {
            LinkedList<Object>[] linkedListArr = this.LIZIZ;
            if (i >= linkedListArr.length) {
                break;
            }
            LinkedList<Object> linkedList = linkedListArr[i];
            if (linkedList != null && !linkedList.isEmpty()) {
                Iterator<Object> it = this.LIZIZ[i].iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next != null) {
                        next.hashCode();
                    }
                }
            }
            i++;
        }
        for (int i2 = 0; i2 < this.LIZLLL.size(); i2++) {
            HashSet<Integer> hashSet = this.LIZLLL.get(this.LIZLLL.keyAt(i2));
            if (hashSet != null && !hashSet.isEmpty()) {
                Iterator<Integer> it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    it2.next();
                }
            }
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i3 = 0; i3 < this.LIZJ.size(); i3++) {
            LinkedList<WeakReference> linkedList2 = this.LIZJ.get(this.LIZJ.keyAt(i3));
            if (linkedList2 != null && !linkedList2.isEmpty()) {
                StringBuilder sb3 = new StringBuilder();
                Iterator<WeakReference> it3 = linkedList2.iterator();
                Class<?> cls = null;
                String name = "";
                while (it3.hasNext()) {
                    WeakReference next2 = it3.next();
                    if (next2.get() != null && (obj = next2.get()) != null) {
                        if (obj.getClass() != cls) {
                            cls = obj.getClass();
                            name = obj.getClass().getName();
                        }
                        sb3.append(" --hashcode ");
                        sb3.append(obj.hashCode());
                        obj.hashCode();
                    }
                }
                if (!name.isEmpty() && sb3.length() > 0) {
                    sb2.append((CharSequence) sb3);
                }
            }
        }
    }

    public final synchronized View LJFF(int i) {
        List<View> list = this.LJIIJ.get(i);
        if (list != null && !list.isEmpty()) {
            View viewRemove = list.remove(0);
            if (viewRemove != null) {
                ViewHolderBootPreloadExp.LIZIZ().LIZLLL();
            }
            return viewRemove;
        }
        return null;
    }

    public C2287301EYb(int i, String str) {
        this.LIZ = str;
        this.LJI = new RunnableC2287311EYc(this, str);
        this.LIZIZ = new LinkedList[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.LIZIZ[i2] = new LinkedList<>();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(int r7, boolean r8) {
        /*
            r6 = this;
            r3 = 0
            if (r7 < 0) goto L6c
            java.util.LinkedList<java.lang.Object>[] r2 = r6.LIZIZ
            int r0 = r2.length
            if (r7 >= r0) goto L6c
            r1 = -1
            if (r8 == 0) goto L56
            int r0 = r6.LJIIIZ
            if (r7 != r0) goto L56
            java.lang.Object r4 = r6.LJIIIIZZ
            if (r4 == 0) goto L56
            r6.LJIIIZ = r1
            r6.LJIIIIZZ = r3
        L17:
            X.14cn r0 = com.ss.android.ugc.aweme.experiment.ViewHolderBootPreloadExp.LIZIZ()
            r0.LIZLLL()
        L1e:
            int r1 = r6.LJFF
            int r0 = r1 + 1
            r6.LJFF = r0
            r0 = 2
            if (r1 <= r0) goto L55
            X.1EYc r5 = r6.LJI
            r5.LIZ()
            boolean r0 = r5.c
            if (r0 != 0) goto L55
            boolean r0 = r5.d
            if (r0 == 0) goto L55
            r3 = 1
            r5.c = r3
            X.0bSi r2 = X.C978530bSi.LIZ
            long r0 = r5.e
            r2.getClass()
            X.C978530bSi.LIZIZ(r5, r0)
            boolean r0 = X.C2287301EYb.LJIIL
            if (r0 == 0) goto L55
            boolean r0 = r5.h
            if (r0 != 0) goto L55
            r5.h = r3
            X.1EYd r2 = new X.1EYd
            r2.<init>()
            r0 = 5000(0x1388, double:2.4703E-320)
            X.C978530bSi.LIZIZ(r2, r0)
        L55:
            return r4
        L56:
            r0 = r2[r7]
            java.lang.Object r4 = r0.pollLast()
            if (r4 != 0) goto L17
            int r0 = r6.LJIIIZ
            if (r7 != r0) goto L1e
            java.lang.Object r0 = r6.LJIIIIZZ
            if (r0 == 0) goto L1e
            r6.LJIIIZ = r1
            r6.LJIIIIZZ = r3
            r4 = r0
            goto L17
        L6c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2287301EYb.LIZ(int, boolean):java.lang.Object");
    }

    public final void LIZJ(int i, Object obj) {
        if (i >= 0 && i < this.LIZIZ.length && obj != null) {
            RunnableC2287311EYc runnableC2287311EYc = this.LJI;
            runnableC2287311EYc.LIZ();
            if (runnableC2287311EYc.d) {
                this.LJII.put(obj.hashCode(), this.LJFF);
                if (LIZLLL(i)) {
                    HashSet<Integer> hashSet = this.LIZLLL.get(i);
                    if (hashSet == null) {
                        hashSet = new HashSet<>();
                        this.LIZLLL.put(i, hashSet);
                    }
                    hashSet.add(Integer.valueOf(obj.hashCode()));
                }
            }
            if (((Boolean) MultiPoolTestLeak.LIZ.getValue()).booleanValue() && MultiPoolRecycleBlackList.LIZ(i) && LJ(i, obj, false)) {
                return;
            }
            this.LIZIZ[i].add(obj);
        }
    }

    public final boolean LJ(int i, Object obj, boolean z) {
        View viewLIZ;
        ViewInfo viewInfo;
        HashSet<Integer> hashSet;
        RunnableC2287311EYc runnableC2287311EYc = this.LJI;
        runnableC2287311EYc.LIZ();
        if (!runnableC2287311EYc.d) {
            return false;
        }
        LinkedList<WeakReference> linkedList = this.LIZJ.get(i);
        if (linkedList == null) {
            linkedList = new LinkedList<>();
            this.LIZJ.put(i, linkedList);
        }
        Lazy lazy = MultiPoolTestLeak.LIZ;
        if ((!((Boolean) lazy.getValue()).booleanValue() || linkedList.size() >= 3) && !z && !linkedList.isEmpty()) {
            if (linkedList.getFirst().get() != null) {
                return false;
            }
            linkedList.removeFirst();
            linkedList.addFirst(new WeakReference(obj));
        } else {
            linkedList.addFirst(new WeakReference(obj));
        }
        if (LIZLLL(i) && (hashSet = this.LIZLLL.get(i)) != null) {
            hashSet.remove(Integer.valueOf(obj.hashCode()));
        }
        if (this.LJ != null && ((Boolean) lazy.getValue()).booleanValue()) {
            C978530bSi c978530bSi = C978530bSi.LIZ;
            ARunnableS180S0200000_49 aRunnableS180S0200000_49 = new ARunnableS180S0200000_49(this, obj, 2);
            c978530bSi.getClass();
            C978530bSi.LIZIZ(aRunnableS180S0200000_49, PageSessionHandleDelay.DEFAULT);
        } else {
            InterfaceC2287331EYe interfaceC2287331EYe = this.LJ;
            if (interfaceC2287331EYe != null) {
                interfaceC2287331EYe.LIZ(obj);
            }
        }
        if (((Boolean) MultiPoolRecycleReportTag.LIZ.getValue()).booleanValue()) {
            if (obj instanceof View) {
                viewLIZ = (View) obj;
            } else if (obj instanceof C1EYW) {
                C1EYW c1eyw = (C1EYW) obj;
                if (c1eyw.LJFF != null) {
                    viewLIZ = c1eyw.LIZ();
                }
            }
            if (viewLIZ != null && (viewInfo = ViewInfoManager.getInstance().getViewInfo(viewLIZ, 0L)) != null) {
                viewInfo.setScene("recycle_pool");
            }
        }
        return true;
    }
}
