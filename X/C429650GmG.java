package X;

import X.InterfaceC429660GmH;
import Y.AComparatorS63S0000000_9;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.ui.ActivityCallbackRegisterLogicComponent$listenerList$1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GmG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C429650GmG<T extends InterfaceC429660GmH> {
    public final Function0<Object> LIZ;
    public final Lazy LIZIZ;

    public final CopyOnWriteArrayList<Triple<Integer, Object, T>> LIZLLL() {
        return (CopyOnWriteArrayList) this.LIZIZ.getValue();
    }

    public C429650GmG(ActivityCallbackRegisterLogicComponent$listenerList$1 currentBiz) {
        Intrinsics.checkNotNullParameter(currentBiz, "currentBiz");
        this.LIZ = currentBiz;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(583));
    }

    public final void LIZIZ(InterfaceC429660GmH listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Iterator<Triple<Integer, Object, T>> it = LIZLLL().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Triple<Integer, Object, T> next = it.next();
            if (next.getFirst().intValue() == listener.hashCode()) {
                if (next != null) {
                    C530450KkS c530450KkS = C530450KkS.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ZAG-E ActivityEventListenerList-addListener: fail ");
                    sb.append(listener.getClass().getSimpleName());
                    sb.append(' ');
                    sb.append(listener);
                    C1G59.LJI(c530450KkS, StringBuilderCache.release(sb));
                    return;
                }
            }
        }
        LIZLLL().add(new Triple<>(Integer.valueOf(listener.hashCode()), this.LIZ.invoke(), listener));
    }

    public final void LJ(int i) {
        Iterator<Triple<Integer, Object, T>> it = LIZLLL().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Triple<Integer, Object, T> next = it.next();
            if (next.getFirst().intValue() == i) {
                if (next != null) {
                    LIZLLL().remove(next);
                    return;
                }
            }
        }
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ZAG-E ActivityEventListenerList-removeListener: fail ");
        sb.append(i);
        C1G59.LJI(c530450KkS, StringBuilderCache.release(sb));
    }

    public final void LJFF(InterfaceC429660GmH listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Iterator<Triple<Integer, Object, T>> it = LIZLLL().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Triple<Integer, Object, T> next = it.next();
            if (next.getFirst().intValue() == listener.hashCode()) {
                if (next != null) {
                    LIZLLL().remove(next);
                    return;
                }
            }
        }
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ZAG-E ActivityEventListenerList-removeListener: fail ");
        sb.append(listener.getClass().getSimpleName());
        sb.append(' ');
        sb.append(listener);
        C1G59.LJI(c530450KkS, StringBuilderCache.release(sb));
    }

    public final List<T> LIZJ(Object obj) {
        Object obj2;
        Object objInvoke = this.LIZ.invoke();
        CopyOnWriteArrayList<Triple<Integer, Object, T>> copyOnWriteArrayListLIZLLL = LIZLLL();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayListLIZLLL, 10));
        Iterator<Triple<Integer, Object, T>> it = copyOnWriteArrayListLIZLLL.iterator();
        while (it.hasNext()) {
            Triple<Integer, Object, T> next = it.next();
            arrayList.add(TuplesKt.to(next.getSecond(), next.getThird()));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            Pair pair = (Pair) next2;
            ((InterfaceC429660GmH) pair.getSecond()).LLIIII();
            if (!C759160TjT.LIZJ(Boolean.TRUE)) {
                Object first = pair.getFirst();
                if (obj == null) {
                    obj2 = objInvoke;
                } else {
                    obj2 = obj;
                }
                if (Intrinsics.areEqual(first, obj2)) {
                }
            }
            arrayList2.add(next2);
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((Pair) it3.next()).getSecond());
        }
        return CollectionsKt___CollectionsKt.reversed(CollectionsKt___CollectionsKt.sortedWith(arrayList3, new AComparatorS63S0000000_9(14)));
    }

    public final void LIZ(int i, InterfaceC429660GmH listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Iterator<Triple<Integer, Object, T>> it = LIZLLL().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Triple<Integer, Object, T> next = it.next();
            if (next.getFirst().intValue() == i) {
                if (next != null) {
                    C530450KkS c530450KkS = C530450KkS.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ZAG-E ActivityEventListenerList-addListener: fail ");
                    sb.append(listener.getClass().getSimpleName());
                    sb.append(' ');
                    sb.append(listener);
                    C1G59.LJI(c530450KkS, StringBuilderCache.release(sb));
                    return;
                }
            }
        }
        LIZLLL().add(new Triple<>(Integer.valueOf(i), this.LIZ.invoke(), listener));
    }
}
