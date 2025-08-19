package com.bytedance.android.livesdk.arch.record;

import X.AbstractC1622330sD6;
import X.C1606520rnb;
import X.C1622070sCg;
import X.C1622430sDG;
import X.InterfaceC1622720sDj;
import Y.AComparatorS812S0100000_32;
import com.bytedance.android.livesdk.arch.state.source.TbRecordState;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.PriorityQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS445S0000000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.ALambdaS969S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class TbRecordManager implements InterfaceC1622720sDj<AbstractC1622330sD6> {
    public final MiddlewareRoomContext LIZ;
    public final DataCenter LIZIZ;
    public final Lazy LIZJ;
    public final PriorityQueue<AbstractC1622330sD6> LIZLLL;
    public final PriorityQueue<AbstractC1622330sD6> LJ;
    public final PriorityQueue<AbstractC1622330sD6> LJFF;

    @Override // X.InterfaceC1622720sDj
    public final Collection<AbstractC1622330sD6> LJIIIIZZ() {
        return CollectionsKt___CollectionsKt.toList(this.LJFF);
    }

    @Override // X.InterfaceC1622720sDj
    public final Collection<AbstractC1622330sD6> LJIIIZ() {
        return CollectionsKt___CollectionsKt.toList(this.LIZLLL);
    }

    @Override // X.InterfaceC1622720sDj
    public final Collection<AbstractC1622330sD6> LLILLL() {
        return CollectionsKt___CollectionsKt.toList(this.LJ);
    }

    @Override // X.InterfaceC1622720sDj
    public final void LIZLLL() {
        this.LIZLLL.clear();
        this.LJ.clear();
        this.LJFF.clear();
    }

    public final C1606520rnb<TbRecordState> LJIIJJI() {
        return (C1606520rnb) this.LIZJ.getValue();
    }

    @Override // X.InterfaceC1622720sDj
    public final Collection<AbstractC1622330sD6> LIZIZ() {
        return CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.toList(this.LIZLLL), (Iterable) CollectionsKt___CollectionsKt.toList(this.LJ)), (Iterable) CollectionsKt___CollectionsKt.toList(this.LJFF));
    }

    @Override // X.InterfaceC1622720sDj
    public final boolean LIZ(C1622070sCg tbComp) {
        C1606520rnb<TbRecordState> c1606520rnbLJIIJJI;
        Intrinsics.checkNotNullParameter(tbComp, "tbComp");
        boolean zRemoveAll = CollectionsKt__MutableCollectionsKt.removeAll(this.LJ, new ALambdaS916S0100000_32((AbstractC1622330sD6) tbComp, 144));
        if (zRemoveAll && (c1606520rnbLJIIJJI = LJIIJJI()) != null) {
            c1606520rnbLJIIJJI.LIZJ(C1622430sDG.LIZ(tbComp, TbRecordState.Action.RemoveShowingRecord));
        }
        return zRemoveAll;
    }

    @Override // X.InterfaceC1622720sDj
    public final void LIZJ(C1622070sCg tbComp) {
        Intrinsics.checkNotNullParameter(tbComp, "tbComp");
        if (!this.LJFF.contains(tbComp)) {
            C1606520rnb<TbRecordState> c1606520rnbLJIIJJI = LJIIJJI();
            if (c1606520rnbLJIIJJI != null) {
                c1606520rnbLJIIJJI.LIZJ(C1622430sDG.LIZ(tbComp, TbRecordState.Action.OfferWaitingRecord));
            }
            this.LJFF.offer(tbComp);
        }
    }

    @Override // X.InterfaceC1622720sDj
    public final void LJ(C1622070sCg tbComp) {
        Intrinsics.checkNotNullParameter(tbComp, "tbComp");
        if (!this.LIZLLL.contains(tbComp)) {
            this.LIZLLL.offer(tbComp);
            C1606520rnb<TbRecordState> c1606520rnbLJIIJJI = LJIIJJI();
            if (c1606520rnbLJIIJJI != null) {
                c1606520rnbLJIIJJI.LIZJ(C1622430sDG.LIZ(tbComp, TbRecordState.Action.OfferPendingRecord));
            }
        }
    }

    @Override // X.InterfaceC1622720sDj
    public final boolean LJFF(AbstractC1622330sD6 tbComp) {
        C1606520rnb<TbRecordState> c1606520rnbLJIIJJI;
        Intrinsics.checkNotNullParameter(tbComp, "tbComp");
        boolean zRemoveAll = CollectionsKt__MutableCollectionsKt.removeAll(this.LIZLLL, new ALambdaS916S0100000_32(tbComp, 144));
        if (zRemoveAll && (c1606520rnbLJIIJJI = LJIIJJI()) != null) {
            c1606520rnbLJIIJJI.LIZJ(C1622430sDG.LIZ(tbComp, TbRecordState.Action.RemovePendingRecord));
        }
        return zRemoveAll;
    }

    @Override // X.InterfaceC1622720sDj
    public final Collection<AbstractC1622330sD6> LJI(int i) {
        PriorityQueue<AbstractC1622330sD6> priorityQueue = this.LJ;
        ArrayList arrayList = new ArrayList();
        Iterator<AbstractC1622330sD6> it = priorityQueue.iterator();
        while (it.hasNext()) {
            AbstractC1622330sD6 next = it.next();
            ToolbarMatchInterface toolbarMatchInterfaceLIZLLL = next.LIZLLL();
            if (toolbarMatchInterfaceLIZLLL != null && toolbarMatchInterfaceLIZLLL.getComponentId() == i) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC1622720sDj
    public final boolean LJII(C1622070sCg tbComp) {
        C1606520rnb<TbRecordState> c1606520rnbLJIIJJI;
        Intrinsics.checkNotNullParameter(tbComp, "tbComp");
        boolean zRemoveAll = CollectionsKt__MutableCollectionsKt.removeAll(this.LJFF, new ALambdaS916S0100000_32((AbstractC1622330sD6) tbComp, 144));
        if (zRemoveAll && (c1606520rnbLJIIJJI = LJIIJJI()) != null) {
            c1606520rnbLJIIJJI.LIZJ(C1622430sDG.LIZ(tbComp, TbRecordState.Action.RemoveWaitingRecord));
        }
        return zRemoveAll;
    }

    @Override // X.InterfaceC1622720sDj
    public final void LJIIJ(C1622070sCg tbComp) {
        Intrinsics.checkNotNullParameter(tbComp, "tbComp");
        if (!this.LJ.contains(tbComp)) {
            this.LJ.offer(tbComp);
            C1606520rnb<TbRecordState> c1606520rnbLJIIJJI = LJIIJJI();
            if (c1606520rnbLJIIJJI != null) {
                c1606520rnbLJIIJJI.LIZJ(C1622430sDG.LIZ(tbComp, TbRecordState.Action.OfferShowingRecord));
            }
        }
    }

    public TbRecordManager(MiddlewareRoomContext roomContext, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = roomContext;
        this.LIZIZ = dataCenter;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 67));
        this.LIZLLL = new PriorityQueue<>(8, new AComparatorS812S0100000_32((Function2) AFLambdaS445S0000000_32.get$arr$(10), 1));
        this.LJ = new PriorityQueue<>(8, new AComparatorS812S0100000_32((Function2) AFLambdaS445S0000000_32.get$arr$(11), 1));
        this.LJFF = new PriorityQueue<>(8, new AComparatorS812S0100000_32((Function2) new ALambdaS969S0100000_32(this, 10), 1));
    }
}
