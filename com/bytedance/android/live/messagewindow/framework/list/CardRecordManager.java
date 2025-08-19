package com.bytedance.android.live.messagewindow.framework.list;

import X.AbstractC1625090sHY;
import X.C1616760s47;
import X.C1623580sF7;
import X.C1623590sF8;
import X.C1623620sFB;
import X.C1623630sFC;
import X.InterfaceC1623880sFb;
import X.InterfaceC1625070sHW;
import Y.AComparatorS812S0100000_32;
import com.bytedance.android.live.room.api.messagewindow.list.RecordAction;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS445S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class CardRecordManager implements InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB> {
    public final C1616760s47<C1623590sF8> LIZ;
    public final List<C1623620sFB> LIZIZ;
    public final List<C1623620sFB> LIZJ;
    public final PriorityQueue<C1623620sFB> LIZLLL;
    public final PriorityQueue<C1623620sFB> LJ;

    @Override // X.InterfaceC1623880sFb
    public final Collection<C1623620sFB> LLJJIJI() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1623880sFb
    public final Collection<C1623620sFB> LLILLL() {
        return CollectionsKt___CollectionsKt.toList(this.LIZLLL);
    }

    @Override // X.InterfaceC1623880sFb
    public final C1623620sFB LLJIJIL() {
        Object obj;
        AbstractC1625090sHY abstractC1625090sHY;
        C1623620sFB c1623620sFBPoll = this.LJ.poll();
        C1616760s47<C1623590sF8> c1616760s47 = this.LIZ;
        RecordAction recordAction = RecordAction.PollWaitingRecord;
        if (c1623620sFBPoll == null || (abstractC1625090sHY = (AbstractC1625090sHY) c1623620sFBPoll.LIZ) == null || (obj = abstractC1625090sHY.b) == null) {
            obj = Unit.INSTANCE;
        }
        c1616760s47.LIZIZ(C1623580sF7.LIZ(recordAction, obj, null, 12));
        return c1623620sFBPoll;
    }

    @Override // X.InterfaceC1623880sFb
    public final void LLILLJJLI() {
        for (C1623620sFB c1623620sFB : this.LIZIZ) {
            if (!((AbstractC1625090sHY) c1623620sFB.LIZ).LJJIII()) {
                LLJI((AbstractC1625090sHY) c1623620sFB.LIZ);
            }
        }
        PriorityQueue<C1623620sFB> priorityQueue = this.LIZLLL;
        if (priorityQueue != null) {
            Iterator<C1623620sFB> it = priorityQueue.iterator();
            while (it.hasNext()) {
                C1623620sFB next = it.next();
                if (!((AbstractC1625090sHY) next.LIZ).LJJIII()) {
                    LLJ((AbstractC1625090sHY) next.LIZ);
                }
            }
        }
        PriorityQueue<C1623620sFB> priorityQueue2 = this.LJ;
        if (priorityQueue2 != null) {
            Iterator<C1623620sFB> it2 = priorityQueue2.iterator();
            while (it2.hasNext()) {
                C1623620sFB next2 = it2.next();
                if (!((AbstractC1625090sHY) next2.LIZ).LJJIII()) {
                    LLJJIII((AbstractC1625090sHY) next2.LIZ);
                }
            }
        }
    }

    @Override // X.InterfaceC1623880sFb
    public final void release() {
        List list;
        this.LIZ.LIZIZ(C1623580sF7.LIZ(RecordAction.ClearAllRecords, Unit.INSTANCE, null, 12));
        ((ArrayList) this.LIZIZ).clear();
        this.LIZLLL.clear();
        PriorityQueue<C1623620sFB> priorityQueue = this.LJ;
        if ((!priorityQueue.isEmpty()) && (list = CollectionsKt___CollectionsKt.toList(priorityQueue)) != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((C1623620sFB) it.next()).LIZ();
            }
        }
        this.LJ.clear();
        ((CopyOnWriteArrayList) this.LIZJ).clear();
    }

    @Override // X.InterfaceC1623880sFb
    public final String LLILZLL() {
        StringBuilder sb = new StringBuilder("\nthe pending list: ");
        ArrayList arrayList = (ArrayList) this.LIZIZ;
        if (arrayList.isEmpty()) {
            sb.append("empty");
        }
        Iterator it = arrayList.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('\n');
            sb2.append(i2);
            sb2.append(' ');
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("id:");
            sb3.append(((AbstractC1625090sHY) ((C1623630sFC) next).LIZ).b);
            sb.append(StringBuilderCache.release(sb3));
            i2 = i3;
        }
        sb.append("\nthe showing list:");
        PriorityQueue<C1623620sFB> priorityQueue = this.LIZLLL;
        if (priorityQueue.isEmpty()) {
            sb.append("empty");
        }
        Iterator<C1623620sFB> it2 = priorityQueue.iterator();
        int i4 = 0;
        while (it2.hasNext()) {
            C1623620sFB next2 = it2.next();
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append('\n');
            sb4.append(i4);
            sb4.append(' ');
            sb.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("id:");
            sb5.append(((AbstractC1625090sHY) next2.LIZ).b);
            sb.append(StringBuilderCache.release(sb5));
            i4 = i5;
        }
        sb.append("\nthe waiting list:");
        PriorityQueue<C1623620sFB> priorityQueue2 = this.LJ;
        if (priorityQueue2.isEmpty()) {
            sb.append("empty");
        }
        Iterator<C1623620sFB> it3 = priorityQueue2.iterator();
        int i6 = 0;
        while (it3.hasNext()) {
            C1623620sFB next3 = it3.next();
            int i7 = i6 + 1;
            if (i6 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append('\n');
            sb6.append(i6);
            sb6.append(' ');
            sb.append(StringBuilderCache.release(sb6));
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("id:");
            sb7.append(((AbstractC1625090sHY) next3.LIZ).b);
            sb.append(StringBuilderCache.release(sb7));
            i6 = i7;
        }
        sb.append("\nthe temporary list:");
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.LIZJ;
        if (copyOnWriteArrayList.isEmpty()) {
            sb.append("empty");
        }
        Iterator it4 = copyOnWriteArrayList.iterator();
        while (it4.hasNext()) {
            Object next4 = it4.next();
            int i8 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append('\n');
            sb8.append(i);
            sb8.append(' ');
            sb.append(StringBuilderCache.release(sb8));
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("id:");
            sb9.append(((AbstractC1625090sHY) ((C1623630sFC) next4).LIZ).b);
            sb.append(StringBuilderCache.release(sb9));
            i = i8;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // X.InterfaceC1623880sFb
    public final void LLJILJIL(AbstractC1625090sHY window) {
        Intrinsics.checkNotNullParameter(window, "window");
        this.LIZ.LIZIZ(C1623580sF7.LIZ(RecordAction.RemoveFromRecords, window.b, window, 4));
        LLJI(window);
        LLJ(window);
        LLJJIII(window);
        LLILZIL(window);
    }

    @Override // X.InterfaceC1623880sFb
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final C1623620sFB LLJI(AbstractC1625090sHY window) {
        Intrinsics.checkNotNullParameter(window, "window");
        this.LIZ.LIZIZ(C1623580sF7.LIZ(RecordAction.RemovePendingRecord, window.b, window, 4));
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            C1623620sFB c1623620sFB = (C1623620sFB) it.next();
            if (Intrinsics.areEqual(c1623620sFB.LIZ, window)) {
                it.remove();
                return c1623620sFB;
            }
        }
        return null;
    }

    @Override // X.InterfaceC1623880sFb
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final C1623620sFB LLJ(AbstractC1625090sHY window) {
        Intrinsics.checkNotNullParameter(window, "window");
        this.LIZ.LIZIZ(C1623580sF7.LIZ(RecordAction.RemoveShowingRecord, window.b, window, 4));
        Iterator<C1623620sFB> it = this.LIZLLL.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C1623620sFB next = it.next();
            if (Intrinsics.areEqual(next.LIZ, window)) {
                it.remove();
                return next;
            }
        }
        return null;
    }

    @Override // X.InterfaceC1623880sFb
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    public final C1623620sFB LLILZIL(AbstractC1625090sHY window) {
        Intrinsics.checkNotNullParameter(window, "window");
        this.LIZ.LIZIZ(C1623580sF7.LIZ(RecordAction.RemoveTemporaryRecord, window.b, window, 4));
        Iterator it = ((CopyOnWriteArrayList) this.LIZJ).iterator();
        while (it.hasNext()) {
            C1623620sFB c1623620sFB = (C1623620sFB) it.next();
            if (Intrinsics.areEqual(c1623620sFB.LIZ, window)) {
                ((CopyOnWriteArrayList) this.LIZJ).remove(c1623620sFB);
                return c1623620sFB;
            }
        }
        return null;
    }

    @Override // X.InterfaceC1623880sFb
    /* renamed from: LIZLLL, reason: merged with bridge method [inline-methods] */
    public final C1623620sFB LLJJIII(AbstractC1625090sHY window) {
        Intrinsics.checkNotNullParameter(window, "window");
        this.LIZ.LIZIZ(C1623580sF7.LIZ(RecordAction.RemoveWaitingRecord, window.b, window, 4));
        Iterator<C1623620sFB> it = this.LJ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C1623620sFB next = it.next();
            if (Intrinsics.areEqual(next.LIZ, window)) {
                next.LIZ();
                it.remove();
                return next;
            }
        }
        return null;
    }

    @Override // X.InterfaceC1623880sFb
    public final boolean LLIZ(InterfaceC1625070sHW window) {
        Intrinsics.checkNotNullParameter(window, "window");
        PriorityQueue<C1623620sFB> priorityQueue = this.LIZLLL;
        if ((priorityQueue instanceof Collection) && priorityQueue.isEmpty()) {
            return false;
        }
        Iterator<C1623620sFB> it = priorityQueue.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().LIZ, window)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC1623880sFb
    public final boolean LLIZLLLIL(AbstractC1625090sHY window) {
        Intrinsics.checkNotNullParameter(window, "window");
        PriorityQueue<C1623620sFB> priorityQueue = this.LJ;
        if ((priorityQueue instanceof Collection) && priorityQueue.isEmpty()) {
            return false;
        }
        Iterator<C1623620sFB> it = priorityQueue.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().LIZ, window)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC1623880sFb
    public final C1623620sFB LLJILJILJ(AbstractC1625090sHY window) {
        C1623620sFB next;
        Intrinsics.checkNotNullParameter(window, "window");
        this.LIZ.LIZIZ(C1623580sF7.LIZ(RecordAction.OfferWaitingRecords, window.b, window, 4));
        Iterator<C1623620sFB> it = this.LJ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.LIZ, window)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1623620sFB c1623620sFB = next;
        if (c1623620sFB == null) {
            C1623620sFB c1623620sFB2 = new C1623620sFB(window);
            this.LJ.add(c1623620sFB2);
            return c1623620sFB2;
        }
        return c1623620sFB;
    }

    @Override // X.InterfaceC1623880sFb
    public final boolean LLJJIJIIJIL(Object identity) {
        Intrinsics.checkNotNullParameter(identity, "identity");
        PriorityQueue<C1623620sFB> priorityQueue = this.LIZLLL;
        if (!(priorityQueue instanceof Collection) || !priorityQueue.isEmpty()) {
            Iterator<C1623620sFB> it = priorityQueue.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((AbstractC1625090sHY) it.next().LIZ).b, identity)) {
                    return true;
                }
            }
        }
        return false;
    }

    public CardRecordManager(C1616760s47<C1623590sF8> recordState) {
        Intrinsics.checkNotNullParameter(recordState, "recordState");
        this.LIZ = recordState;
        this.LIZIZ = new ArrayList();
        this.LIZJ = new CopyOnWriteArrayList();
        this.LIZLLL = new PriorityQueue<>(6, new AComparatorS812S0100000_32((Function2) AFLambdaS445S0000000_32.get$arr$(5), 0));
        this.LJ = new PriorityQueue<>(6, new AComparatorS812S0100000_32((Function2) AFLambdaS445S0000000_32.get$arr$(6), 0));
    }

    @Override // X.InterfaceC1623880sFb
    public final void LLILZ(AbstractC1625090sHY window) {
        Intrinsics.checkNotNullParameter(window, "window");
        this.LIZ.LIZIZ(C1623580sF7.LIZ(RecordAction.OfferPendingRecord, window.b, window, 4));
        List<C1623620sFB> list = this.LIZIZ;
        if (!(list instanceof Collection) || !((ArrayList) list).isEmpty()) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                if (!(!Intrinsics.areEqual(((C1623630sFC) it.next()).LIZ, window))) {
                    return;
                }
            }
        }
        if (list != null) {
            list.add(new C1623620sFB(window));
        }
    }

    @Override // X.InterfaceC1623880sFb
    public final boolean LLJILLL(AbstractC1625090sHY window) {
        Intrinsics.checkNotNullParameter(window, "window");
        List listPlus = CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.plus((Collection) this.LIZIZ, (Iterable) this.LIZLLL), (Iterable) this.LJ), (Iterable) this.LIZJ);
        if ((listPlus instanceof Collection) && listPlus.isEmpty()) {
            return false;
        }
        Iterator it = listPlus.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((C1623630sFC) it.next()).LIZ, window)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC1623880sFb
    public final void LLJJ(AbstractC1625090sHY window) {
        Intrinsics.checkNotNullParameter(window, "window");
        this.LIZ.LIZIZ(C1623580sF7.LIZ(RecordAction.OfferShowingRecord, window.b, window, 4));
        PriorityQueue<C1623620sFB> priorityQueue = this.LIZLLL;
        if (!(priorityQueue instanceof Collection) || !priorityQueue.isEmpty()) {
            Iterator<C1623620sFB> it = priorityQueue.iterator();
            while (it.hasNext()) {
                if (!(!Intrinsics.areEqual(it.next().LIZ, window))) {
                    return;
                }
            }
        }
        priorityQueue.add(new C1623620sFB(window));
    }

    @Override // X.InterfaceC1623880sFb
    public final void LLJJI(AbstractC1625090sHY window) {
        Intrinsics.checkNotNullParameter(window, "window");
        this.LIZ.LIZIZ(C1623580sF7.LIZ(RecordAction.OfferTemporaryRecord, window.b, window, 4));
        List<C1623620sFB> list = this.LIZJ;
        if (!(list instanceof Collection) || !((CopyOnWriteArrayList) list).isEmpty()) {
            Iterator it = ((CopyOnWriteArrayList) list).iterator();
            while (it.hasNext()) {
                if (!(!Intrinsics.areEqual(((C1623630sFC) it.next()).LIZ, window))) {
                    return;
                }
            }
        }
        if (list != null) {
            list.add(new C1623620sFB(window));
        }
    }
}
