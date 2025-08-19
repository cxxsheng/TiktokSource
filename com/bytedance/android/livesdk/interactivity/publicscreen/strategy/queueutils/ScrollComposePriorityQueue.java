package com.bytedance.android.livesdk.interactivity.publicscreen.strategy.queueutils;

import X.AbstractC1587520rIx;
import X.C1577160r2F;
import X.C1577170r2G;
import X.C1577190r2I;
import X.C1590360rNX;
import X.InterfaceC1590130rNA;
import android.os.Build;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;
import kotlin.comparisons.ComparisonsKt___ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ScrollComposePriorityQueue implements InterfaceC1590130rNA {
    public static final C1577160r2F LJI = C1577160r2F.a;
    public static final C1577170r2G LJII = C1577170r2G.a;
    public static final C1577190r2I LJIIIIZZ = C1577190r2I.a;
    public final boolean LIZ;
    public final C1590360rNX LIZIZ;
    public final Queue<AbstractC1587520rIx<?>> LIZJ;
    public final Queue<AbstractC1587520rIx<?>> LIZLLL;
    public final Queue<AbstractC1587520rIx<?>> LJ;
    public final Queue<AbstractC1587520rIx<?>> LJFF;

    @Override // X.InterfaceC1590130rNA
    public final void clear() {
        this.LIZJ.clear();
        ((ArrayDeque) this.LIZLLL).clear();
        ((ArrayDeque) this.LJ).clear();
        ((ArrayDeque) this.LJFF).clear();
    }

    @Override // X.InterfaceC1590130rNA
    public final int size() {
        return this.LIZJ.size() + ((ArrayDeque) this.LIZLLL).size() + ((ArrayDeque) this.LJ).size() + ((ArrayDeque) this.LJFF).size();
    }

    @Override // X.InterfaceC1590130rNA
    public final List<AbstractC1587520rIx<?>> LJ(Function1<? super AbstractC1587520rIx<?>, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        LIZ(this.LIZJ.iterator(), arrayList, predicate);
        LIZ(((ArrayDeque) this.LIZLLL).iterator(), arrayList, predicate);
        LIZ(((ArrayDeque) this.LJ).iterator(), arrayList, predicate);
        LIZ(((ArrayDeque) this.LJFF).iterator(), arrayList, predicate);
        return arrayList;
    }

    @Override // X.InterfaceC1590130rNA
    public final List<AbstractC1587520rIx<?>> LJFF(Function1<? super AbstractC1587520rIx<?>, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        LJI(this.LIZJ.iterator(), arrayList, predicate);
        LJI(((ArrayDeque) this.LIZLLL).iterator(), arrayList, predicate);
        LJI(((ArrayDeque) this.LJ).iterator(), arrayList, predicate);
        LJI(((ArrayDeque) this.LJFF).iterator(), arrayList, predicate);
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1590130rNA
    public final AbstractC1587520rIx<?> LIZIZ(Function1<? super AbstractC1587520rIx<?>, Boolean> predicate) {
        Object obj;
        Object next;
        Object next2;
        Object next3;
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Iterator it = this.LIZJ.iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (predicate.invoke(next).booleanValue()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        AbstractC1587520rIx<?> abstractC1587520rIx = (AbstractC1587520rIx) next;
        if (abstractC1587520rIx == null) {
            Iterator it2 = ((ArrayDeque) this.LIZLLL).iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (predicate.invoke(next2).booleanValue()) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            AbstractC1587520rIx<?> abstractC1587520rIx2 = (AbstractC1587520rIx) next2;
            if (abstractC1587520rIx2 == null) {
                Iterator it3 = ((ArrayDeque) this.LJ).iterator();
                while (true) {
                    if (it3.hasNext()) {
                        next3 = it3.next();
                        if (predicate.invoke(next3).booleanValue()) {
                            break;
                        }
                    } else {
                        next3 = null;
                        break;
                    }
                }
                AbstractC1587520rIx<?> abstractC1587520rIx3 = (AbstractC1587520rIx) next3;
                if (abstractC1587520rIx3 == null) {
                    Iterator it4 = ((ArrayDeque) this.LJFF).iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            break;
                        }
                        Object next4 = it4.next();
                        if (predicate.invoke(next4).booleanValue()) {
                            obj = next4;
                            break;
                        }
                    }
                    return (AbstractC1587520rIx) obj;
                }
                return abstractC1587520rIx3;
            }
            return abstractC1587520rIx2;
        }
        return abstractC1587520rIx;
    }

    public ScrollComposePriorityQueue(boolean z, C1590360rNX c1590360rNX) {
        Queue<AbstractC1587520rIx<?>> arrayDeque;
        this.LIZ = z;
        this.LIZIZ = c1590360rNX;
        if (z) {
            if (Build.VERSION.SDK_INT >= 24) {
                arrayDeque = new PriorityQueue<>(LJIIIIZZ);
            } else {
                arrayDeque = new PriorityQueue<>(100, LJIIIIZZ);
            }
        } else {
            arrayDeque = new ArrayDeque<>();
        }
        this.LIZJ = arrayDeque;
        this.LIZLLL = new ArrayDeque();
        this.LJ = new ArrayDeque();
        this.LJFF = new ArrayDeque(5);
    }

    @Override // X.InterfaceC1590130rNA
    public final AbstractC1587520rIx<?> LIZJ(PriorityMessageStrategy priorityMessageStrategy, boolean z) {
        Object next;
        long jLongValue;
        Long lLJIIZILJ;
        Long lLJIIZILJ2;
        if (!z) {
            if (((ArrayDeque) this.LJFF).isEmpty() && priorityMessageStrategy != null) {
                priorityMessageStrategy.LIZ(this.LIZJ, this.LIZLLL, this.LJ, this.LJFF);
            }
            C1590360rNX c1590360rNX = this.LIZIZ;
            if (c1590360rNX != null && (!c1590360rNX.LJ)) {
                Queue<AbstractC1587520rIx<?>> scrollQueue = this.LJFF;
                c1590360rNX.getClass();
                Intrinsics.checkNotNullParameter(scrollQueue, "scrollQueue");
                return c1590360rNX.LIZ(scrollQueue);
            }
            return (AbstractC1587520rIx) ((ArrayDeque) this.LJFF).poll();
        }
        if (this.LIZ) {
            Iterator<T> it = this.LIZJ.iterator();
            if (!it.hasNext()) {
                next = null;
            } else {
                next = it.next();
                if (it.hasNext()) {
                    Long lLJIIZILJ3 = ((AbstractC1587520rIx) next).LJIIZILJ();
                    do {
                        Object next2 = it.next();
                        Long lLJIIZILJ4 = ((AbstractC1587520rIx) next2).LJIIZILJ();
                        if (lLJIIZILJ3.compareTo(lLJIIZILJ4) > 0) {
                            next = next2;
                            lLJIIZILJ3 = lLJIIZILJ4;
                        }
                    } while (it.hasNext());
                }
            }
            AbstractC1587520rIx<?> abstractC1587520rIx = (AbstractC1587520rIx) next;
            Queue queue = (Queue) ComparisonsKt___ComparisonsKt.minOf(this.LIZLLL, this.LJ, LJI);
            long jLongValue2 = Long.MAX_VALUE;
            if (abstractC1587520rIx != null && (lLJIIZILJ2 = abstractC1587520rIx.LJIIZILJ()) != null) {
                jLongValue = lLJIIZILJ2.longValue();
            } else {
                jLongValue = Long.MAX_VALUE;
            }
            AbstractC1587520rIx abstractC1587520rIx2 = (AbstractC1587520rIx) queue.peek();
            if (abstractC1587520rIx2 != null && (lLJIIZILJ = abstractC1587520rIx2.LJIIZILJ()) != null) {
                jLongValue2 = lLJIIZILJ.longValue();
            }
            if (jLongValue < jLongValue2) {
                if (abstractC1587520rIx != null) {
                    new ALambdaS863S0100000_32(abstractC1587520rIx, (AbstractC1587520rIx<?>) 317);
                }
                this.LIZJ.remove(abstractC1587520rIx);
                return abstractC1587520rIx;
            }
            AbstractC1587520rIx abstractC1587520rIx3 = (AbstractC1587520rIx) queue.peek();
            if (abstractC1587520rIx3 != null) {
                new ALambdaS863S0100000_32(abstractC1587520rIx3, (AbstractC1587520rIx<?>) 318);
            }
            return (AbstractC1587520rIx) queue.poll();
        }
        return (AbstractC1587520rIx) ((Queue) ComparisonsKt___ComparisonsKt.minOf(this.LIZJ, this.LIZLLL, this.LJ, LJI)).poll();
    }

    public final void LIZ(Iterator<? extends AbstractC1587520rIx<?>> it, List<AbstractC1587520rIx<?>> list, Function1<? super AbstractC1587520rIx<?>, Boolean> function1) {
        while (it.hasNext()) {
            AbstractC1587520rIx<?> next = it.next();
            if (!function1.invoke(next).booleanValue()) {
                it.remove();
                ((ArrayList) list).add(next);
            } else {
                return;
            }
        }
    }

    public final void LJI(Iterator<? extends AbstractC1587520rIx<?>> it, List<AbstractC1587520rIx<?>> list, Function1<? super AbstractC1587520rIx<?>, Boolean> function1) {
        while (it.hasNext()) {
            AbstractC1587520rIx<?> next = it.next();
            if (function1.invoke(next).booleanValue()) {
                it.remove();
                ((ArrayList) list).add(next);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b1  */
    @Override // X.InterfaceC1590130rNA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(int r8, X.AbstractC1587520rIx<?> r9, kotlin.jvm.functions.Function2<? super X.AbstractC1587520rIx<?>, ? super java.util.List<? extends X.AbstractC1587520rIx<?>>, kotlin.Unit> r10) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.publicscreen.strategy.queueutils.ScrollComposePriorityQueue.LIZLLL(int, X.0rIx, kotlin.jvm.functions.Function2):void");
    }
}
