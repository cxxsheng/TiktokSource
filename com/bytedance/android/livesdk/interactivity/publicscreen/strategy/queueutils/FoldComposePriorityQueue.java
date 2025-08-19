package com.bytedance.android.livesdk.interactivity.publicscreen.strategy.queueutils;

import X.AbstractC1587520rIx;
import X.C1577180r2H;
import X.C261490A6m;
import X.InterfaceC1590130rNA;
import android.os.Build;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS557S0200000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes27.dex */
public final class FoldComposePriorityQueue implements InterfaceC1590130rNA {
    public static final C1577180r2H LJ = C1577180r2H.a;
    public final Queue<AbstractC1587520rIx<?>> LIZ;
    public final Queue<AbstractC1587520rIx<?>> LIZIZ;
    public final Queue<AbstractC1587520rIx<?>> LIZJ;
    public final Queue<AbstractC1587520rIx<?>> LIZLLL;

    @Override // X.InterfaceC1590130rNA
    public final void clear() {
        this.LIZ.clear();
        ((ArrayDeque) this.LIZIZ).clear();
        ((ArrayDeque) this.LIZLLL).clear();
    }

    @Override // X.InterfaceC1590130rNA
    public final int size() {
        return this.LIZ.size() + ((ArrayDeque) this.LIZIZ).size() + ((ArrayDeque) this.LIZLLL).size();
    }

    public FoldComposePriorityQueue() {
        PriorityQueue priorityQueue;
        if (Build.VERSION.SDK_INT >= 24) {
            priorityQueue = new PriorityQueue(LJ);
        } else {
            priorityQueue = new PriorityQueue(32, LJ);
        }
        this.LIZ = priorityQueue;
        this.LIZIZ = new ArrayDeque();
        this.LIZJ = new ArrayDeque();
        this.LIZLLL = new ArrayDeque(5);
    }

    @Override // X.InterfaceC1590130rNA
    public final List<AbstractC1587520rIx<?>> LJ(Function1<? super AbstractC1587520rIx<?>, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        LIZ(this.LIZ.iterator(), arrayList, predicate);
        LIZ(((ArrayDeque) this.LIZIZ).iterator(), arrayList, predicate);
        LIZ(((ArrayDeque) this.LIZLLL).iterator(), arrayList, predicate);
        return arrayList;
    }

    @Override // X.InterfaceC1590130rNA
    public final List<AbstractC1587520rIx<?>> LJFF(Function1<? super AbstractC1587520rIx<?>, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        LJI(this.LIZ.iterator(), arrayList, predicate);
        LJI(((ArrayDeque) this.LIZIZ).iterator(), arrayList, predicate);
        LJI(((ArrayDeque) this.LIZLLL).iterator(), arrayList, predicate);
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1590130rNA
    public final AbstractC1587520rIx<?> LIZIZ(Function1<? super AbstractC1587520rIx<?>, Boolean> predicate) {
        Object obj;
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Iterator it = this.LIZ.iterator();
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
            Iterator it2 = ((ArrayDeque) this.LIZIZ).iterator();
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
                Iterator it3 = ((ArrayDeque) this.LIZLLL).iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    Object next3 = it3.next();
                    if (predicate.invoke(next3).booleanValue()) {
                        obj = next3;
                        break;
                    }
                }
                return (AbstractC1587520rIx) obj;
            }
            return abstractC1587520rIx2;
        }
        return abstractC1587520rIx;
    }

    @Override // X.InterfaceC1590130rNA
    public final AbstractC1587520rIx<?> LIZJ(PriorityMessageStrategy priorityMessageStrategy, boolean z) {
        Object next;
        long jLongValue;
        Long lLJIIZILJ;
        Long lLJIIZILJ2;
        if (!z) {
            if (((ArrayDeque) this.LIZLLL).isEmpty() && priorityMessageStrategy != null) {
                priorityMessageStrategy.LIZ(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL);
            }
            return (AbstractC1587520rIx) ((ArrayDeque) this.LIZLLL).poll();
        }
        Iterator<T> it = this.LIZ.iterator();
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
        long jLongValue2 = Long.MAX_VALUE;
        if (abstractC1587520rIx != null && (lLJIIZILJ2 = abstractC1587520rIx.LJIIZILJ()) != null) {
            jLongValue = lLJIIZILJ2.longValue();
        } else {
            jLongValue = Long.MAX_VALUE;
        }
        AbstractC1587520rIx abstractC1587520rIx2 = (AbstractC1587520rIx) ((ArrayDeque) this.LIZIZ).peek();
        if (abstractC1587520rIx2 != null && (lLJIIZILJ = abstractC1587520rIx2.LJIIZILJ()) != null) {
            jLongValue2 = lLJIIZILJ.longValue();
        }
        if (jLongValue < jLongValue2) {
            if (abstractC1587520rIx != null) {
                new ALambdaS863S0100000_32(abstractC1587520rIx, (AbstractC1587520rIx<?>) 310);
            }
            this.LIZ.remove(abstractC1587520rIx);
            return abstractC1587520rIx;
        }
        AbstractC1587520rIx abstractC1587520rIx3 = (AbstractC1587520rIx) ((ArrayDeque) this.LIZIZ).peek();
        if (abstractC1587520rIx3 != null) {
            new ALambdaS863S0100000_32(abstractC1587520rIx3, (AbstractC1587520rIx<?>) 311);
        }
        return (AbstractC1587520rIx) ((ArrayDeque) this.LIZIZ).poll();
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

    @Override // X.InterfaceC1590130rNA
    public final void LIZLLL(int i, AbstractC1587520rIx<?> data, Function2<? super AbstractC1587520rIx<?>, ? super List<? extends AbstractC1587520rIx<?>>, Unit> callback) {
        boolean zAreEqual;
        C261490A6m personalizedInfo;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        IPublicAreaCommon iPublicAreaCommonLJJ = data.LJJ();
        int i2 = 0;
        if (iPublicAreaCommonLJJ != null && (personalizedInfo = iPublicAreaCommonLJJ.getPersonalizedInfo()) != null) {
            zAreEqual = Intrinsics.areEqual(personalizedInfo.b, Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            new ALambdaS557S0200000_32(data, (AbstractC1587520rIx<?>) objectRef, (Ref.ObjectRef<String>) 56);
            this.LIZ.add(data);
            data.LIZ = "高优折叠消息";
        } else {
            new ALambdaS557S0200000_32(data, (AbstractC1587520rIx<?>) objectRef, (Ref.ObjectRef<String>) 57);
            ((ArrayDeque) this.LIZIZ).add(data);
            data.LIZ = "普通折叠消息";
        }
        if (size() > i) {
            ArrayList arrayList = new ArrayList();
            int size = size() - i;
            if (size > 0) {
                do {
                    AbstractC1587520rIx<?> abstractC1587520rIxLIZJ = LIZJ(null, true);
                    if (abstractC1587520rIxLIZJ != null) {
                        arrayList.add(abstractC1587520rIxLIZJ);
                    }
                    i2++;
                } while (i2 < size);
            }
            callback.invoke(data, arrayList);
            return;
        }
        callback.invoke(data, null);
    }
}
