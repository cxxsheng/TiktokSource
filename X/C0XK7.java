package X;

import Y.AObjectS30S0210000_20;
import Y.AObjectS332S0200000_20;
import Y.AObjectS47S0201000_20;
import Y.AObjectS500S0100000_20;
import Y.AObjectS86S0101000_20;
import com.bytedance.ies.ezlist.paging.EzPagingEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* renamed from: X.0XK7, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XK7<T> implements InterfaceC847830X7q<T> {
    public final InterfaceC850180XGr<T> LIZ;
    public List<T> LIZIZ = new ArrayList();
    public final C0XKG LIZJ = new C0XKG();

    @Override // X.InterfaceC847830X7q
    public final List<T> getData() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC847830X7q
    public final void clear() {
        this.LIZJ.LIZ(new AObjectS500S0100000_20(this, 0));
    }

    @Override // X.InterfaceC847830X7q
    public final int size() {
        C0XKG c0xkg = this.LIZJ;
        AObjectS500S0100000_20 aObjectS500S0100000_20 = new AObjectS500S0100000_20(this, 1);
        c0xkg.getClass();
        ReentrantReadWriteLock.ReadLock lock = c0xkg.LIZ.readLock();
        lock.lock();
        try {
            Object objInvoke = aObjectS500S0100000_20.invoke();
            lock.unlock();
            return ((Number) objInvoke).intValue();
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    @Override // X.InterfaceC847830X7q
    public final void LIZJ(int i) {
        this.LIZJ.LIZ(new AObjectS86S0101000_20(i, this, 1));
    }

    @Override // X.InterfaceC847830X7q
    public final void add(T t2) {
        this.LIZJ.LIZ(new AObjectS332S0200000_20(this, t2, 1));
    }

    @Override // X.InterfaceC847830X7q
    public final void remove(T t2) {
        this.LIZJ.LIZ(new AObjectS332S0200000_20(this, t2, 3));
    }

    public C0XK7(InterfaceC850180XGr<T> interfaceC850180XGr) {
        this.LIZ = interfaceC850180XGr;
    }

    @Override // X.InterfaceC847830X7q
    public final void LJFF(Set<? extends T> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.LIZJ.LIZ(new AObjectS332S0200000_20(this, items, 2));
    }

    @Override // X.InterfaceC847830X7q
    public final void LJII(List<? extends T> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.LIZJ.LIZ(new AObjectS332S0200000_20(this, items, 0));
    }

    @Override // X.InterfaceC847830X7q
    public final T get(int i) {
        C0XKG c0xkg = this.LIZJ;
        AObjectS86S0101000_20 aObjectS86S0101000_20 = new AObjectS86S0101000_20(i, this, 0);
        c0xkg.getClass();
        ReentrantReadWriteLock.ReadLock lock = c0xkg.LIZ.readLock();
        lock.lock();
        try {
            return (T) aObjectS86S0101000_20.invoke();
        } finally {
            lock.unlock();
        }
    }

    @Override // X.InterfaceC847830X7q
    public final void LIZLLL(int i, T t2) {
        this.LIZJ.LIZ(new AObjectS47S0201000_20(i, this, t2, 2));
    }

    @Override // X.InterfaceC847830X7q
    public final void LJIIIIZZ(int i, T t2) {
        this.LIZJ.LIZ(new AObjectS47S0201000_20(i, this, t2, 0));
    }

    @Override // X.InterfaceC847830X7q
    public final void LJ(final List list, final IntRange range) {
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZJ.LIZ(new Function0() { // from class: X.0XK8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                IntRange intRange;
                IntRange intRange2 = range;
                C0XK7 c0xk7 = this;
                List list2 = list;
                if (intRange2.getFirst() >= 0 && intRange2.getFirst() < ((ArrayList) c0xk7.LIZIZ).size() && intRange2.getLast() >= 0 && intRange2.getLast() < ((ArrayList) c0xk7.LIZIZ).size() && !intRange2.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = (ArrayList) c0xk7.LIZIZ;
                    List listSubList = arrayList2.subList(intRange2.getFirst(), intRange2.getLast() + 1);
                    arrayList.addAll(listSubList);
                    arrayList2.removeAll(listSubList);
                    ((ArrayList) c0xk7.LIZIZ).addAll(intRange2.getFirst(), list2);
                    if (list2.isEmpty()) {
                        intRange = null;
                    } else {
                        intRange = new IntRange(intRange2.getFirst(), (intRange2.getFirst() + list2.size()) - 1);
                    }
                    InterfaceC850180XGr<T> interfaceC850180XGr = c0xk7.LIZ;
                    if (interfaceC850180XGr != 0) {
                        interfaceC850180XGr.onEvent(new C0XKA(c0xk7.LIZIZ, intRange2, arrayList, intRange));
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.InterfaceC847830X7q
    public final void LJI(int i, List<? extends T> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.LIZJ.LIZ(new AObjectS47S0201000_20(this, i, items, 1));
    }

    @Override // X.InterfaceC850250XGy
    public final void LIZ(Object obj, List items, boolean z) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.LIZJ.LIZ(new AObjectS30S0210000_20(this, items, z, 1));
    }

    @Override // X.InterfaceC850250XGy
    public final void LJIIIZ(Object obj, List items, boolean z) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.LIZJ.LIZ(new AObjectS30S0210000_20(this, items, z, 0));
    }

    @Override // X.InterfaceC850250XGy
    public final void LIZIZ(Object obj, final List items, final boolean z, final boolean z2) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.LIZJ.LIZ(new Function0() { // from class: X.0XGu
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                C0XK7 c0xk7 = this.a;
                List list = items;
                boolean z3 = z;
                boolean z4 = z2;
                List<T> list2 = c0xk7.LIZIZ;
                ArrayList arrayList = new ArrayList();
                c0xk7.LIZIZ = arrayList;
                arrayList.addAll(list);
                InterfaceC850180XGr<T> interfaceC850180XGr = c0xk7.LIZ;
                if (interfaceC850180XGr != 0) {
                    interfaceC850180XGr.onEvent(new EzPagingEvent.Success.Refresh(z3, c0xk7.LIZIZ, list2, z4));
                }
                return Unit.INSTANCE;
            }
        });
    }
}
