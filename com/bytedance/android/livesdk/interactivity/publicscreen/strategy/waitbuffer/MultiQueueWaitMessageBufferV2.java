package com.bytedance.android.livesdk.interactivity.publicscreen.strategy.waitbuffer;

import X.AbstractC1587520rIx;
import X.AbstractC1590110rN8;
import X.C1577170r2G;
import X.C1589750rMY;
import X.C1590140rNB;
import X.C1590170rNE;
import X.C1590350rNW;
import X.C1590360rNX;
import X.C1590390rNa;
import X.C1590420rNd;
import X.C1590430rNe;
import X.C1590440rNf;
import X.C1590450rNg;
import X.C1590460rNh;
import X.InterfaceC1590130rNA;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.message.IRoomMessage;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.interactivity.ChatAlignStreamConfig;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.model.PublicScreenIndividualPriorityState;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper;
import com.bytedance.android.livesdk.interactivity.publicscreen.strategy.queueutils.FoldComposePriorityQueue;
import com.bytedance.android.livesdk.interactivity.publicscreen.strategy.queueutils.PriorityMessageStrategy;
import com.bytedance.android.livesdk.interactivity.publicscreen.strategy.queueutils.ScrollComposePriorityQueue;
import com.bytedance.android.livesdk.interactivity.utils.PublicScreenMessageMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import io.reactivex.disposables.Disposable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import kotlin.Unit;
import kotlin.comparisons.ComparisonsKt___ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS31S0000100_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.ALambdaS969S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes27.dex */
public final class MultiQueueWaitMessageBufferV2 extends AbstractC1590110rN8 {
    public final int LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public final Queue<AbstractC1587520rIx<?>> LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final Disposable LJIIIIZZ;
    public final C1590360rNX LJIIIZ;
    public final ScrollComposePriorityQueue LJIIJ;
    public final C1590420rNd LJIIJJI;
    public final C1590430rNe LJIIL;
    public final C1590440rNf LJIILIIL;
    public final C1590460rNh LJIILJJIL;
    public PriorityMessageStrategy LJIILL;
    public final C1590450rNg LJIILLIIL;
    public final Queue<AbstractC1587520rIx<?>> LJIIZILJ;
    public final Queue<AbstractC1587520rIx<?>> LJIJ;
    public final InterfaceC1590130rNA LJIJI;

    @Override // X.InterfaceC1589700rMT
    public final void onUnload() {
        Disposable disposable = this.LJIIIIZZ;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC1589700rMT
    public final int LIZIZ() {
        if (this.LJ) {
            return 0;
        }
        return ((ArrayDeque) this.LJIIZILJ).size();
    }

    @Override // X.InterfaceC1589700rMT
    public final int LJIIJ() {
        if (this.LJ) {
            return 0;
        }
        return ((ArrayDeque) this.LJIJ).size();
    }

    @Override // X.InterfaceC1589700rMT
    public final int LJIIJJI() {
        return this.LJIIJ.size() + ((ArrayDeque) this.LJFF).size();
    }

    @Override // X.InterfaceC1589700rMT
    public final void clearAll() {
        this.LJIJI.clear();
        this.LJIIJ.clear();
    }

    @Override // X.InterfaceC1589700rMT
    public final int LJ() {
        return this.LJIIJ.size() + ((ArrayDeque) this.LJFF).size() + this.LJIJI.size();
    }

    @Override // X.InterfaceC1589700rMT
    public final boolean LJIIIIZZ() {
        if (!((ArrayDeque) this.LJFF).isEmpty() || this.LJIIJ.size() != 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1589700rMT
    public final long LJIIL() {
        Object obj;
        Object next;
        Object next2;
        Object next3;
        ScrollComposePriorityQueue scrollComposePriorityQueue = this.LJIIJ;
        AFLambdaS390S0000000_32 predicate = AFLambdaS390S0000000_32.get$arr$(294);
        scrollComposePriorityQueue.getClass();
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Iterator<T> it = scrollComposePriorityQueue.LIZJ.iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (((Boolean) predicate.invoke(next)).booleanValue()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Iterator it2 = ((ArrayDeque) scrollComposePriorityQueue.LIZLLL).iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (((Boolean) predicate.invoke(next2)).booleanValue()) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        Iterator it3 = ((ArrayDeque) scrollComposePriorityQueue.LJ).iterator();
        while (true) {
            if (it3.hasNext()) {
                next3 = it3.next();
                if (((Boolean) predicate.invoke(next3)).booleanValue()) {
                    break;
                }
            } else {
                next3 = null;
                break;
            }
        }
        Iterator it4 = ((ArrayDeque) scrollComposePriorityQueue.LJFF).iterator();
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            Object next4 = it4.next();
            if (((Boolean) predicate.invoke(next4)).booleanValue()) {
                obj = next4;
                break;
            }
        }
        C1577170r2G c1577170r2G = ScrollComposePriorityQueue.LJII;
        AbstractC1587520rIx abstractC1587520rIx = (AbstractC1587520rIx) ComparisonsKt___ComparisonsKt.minOf(ComparisonsKt___ComparisonsKt.minOf(next, next2, c1577170r2G), ComparisonsKt___ComparisonsKt.minOf(next3, obj, c1577170r2G), c1577170r2G);
        if (abstractC1587520rIx != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long lLJIIZILJ = abstractC1587520rIx.LJIIZILJ();
            Intrinsics.checkNotNullExpressionValue(lLJIIZILJ, "getMessageReceiveTime(...)");
            return jCurrentTimeMillis - lLJIIZILJ.longValue();
        }
        return 0L;
    }

    @Override // X.InterfaceC1589700rMT
    public final void LJIIIZ(long j) {
        C1590360rNX c1590360rNX = this.LJIIIZ;
        if (c1590360rNX != null) {
            c1590360rNX.LIZLLL = j;
        }
    }

    @Override // X.InterfaceC1589700rMT
    public final AbstractC1587520rIx<?> LIZ(Function1<? super AbstractC1587520rIx<?>, Boolean> predicate) {
        Object next;
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        AbstractC1587520rIx<?> abstractC1587520rIxLIZIZ = this.LJIJI.LIZIZ(predicate);
        if (abstractC1587520rIxLIZIZ == null) {
            AbstractC1587520rIx<?> abstractC1587520rIxLIZIZ2 = this.LJIIJ.LIZIZ(predicate);
            if (abstractC1587520rIxLIZIZ2 == null) {
                Iterator it = ((ArrayDeque) this.LJFF).iterator();
                while (true) {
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
                return (AbstractC1587520rIx) next;
            }
            return abstractC1587520rIxLIZIZ2;
        }
        return abstractC1587520rIxLIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1589700rMT
    public final void LIZJ(Function1<? super AbstractC1587520rIx<?>, Unit> operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        ScrollComposePriorityQueue scrollComposePriorityQueue = this.LJIIJ;
        scrollComposePriorityQueue.getClass();
        Iterator<T> it = scrollComposePriorityQueue.LIZJ.iterator();
        while (it.hasNext()) {
            operation.invoke(it.next());
        }
        Iterator it2 = ((ArrayDeque) scrollComposePriorityQueue.LIZLLL).iterator();
        while (it2.hasNext()) {
            operation.invoke(it2.next());
        }
        Iterator it3 = ((ArrayDeque) scrollComposePriorityQueue.LJ).iterator();
        while (it3.hasNext()) {
            operation.invoke(it3.next());
        }
        Iterator it4 = ((ArrayDeque) scrollComposePriorityQueue.LJFF).iterator();
        while (it4.hasNext()) {
            operation.invoke(it4.next());
        }
    }

    @Override // X.AbstractC1590110rN8, X.InterfaceC1589700rMT
    public final void LIZLLL(PublicScreenIndividualPriorityState state) {
        PriorityMessageStrategy priorityMessageStrategy;
        Intrinsics.checkNotNullParameter(state, "state");
        if (this.LJI) {
            this.LJIILL = this.LJIILJJIL;
            PublicScreenMessageMonitor publicScreenMessageMonitor = PublicScreenMessageMonitor.LIZ;
            PublicScreenMessageMonitor.LJIJJLI().LIZJ++;
            return;
        }
        int i = C1589750rMY.LIZ[state.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    AFLambdaS330S0000000_32 log = AFLambdaS330S0000000_32.get$arr$(344);
                    Intrinsics.checkNotNullParameter(log, "log");
                    priorityMessageStrategy = this.LJIIJJI;
                } else {
                    PublicScreenMessageMonitor publicScreenMessageMonitor2 = PublicScreenMessageMonitor.LIZ;
                    PublicScreenMessageMonitor.LJIJJLI().LIZIZ++;
                    priorityMessageStrategy = this.LJIILIIL;
                }
            } else {
                PublicScreenMessageMonitor publicScreenMessageMonitor3 = PublicScreenMessageMonitor.LIZ;
                PublicScreenMessageMonitor.LJIJJLI().LIZ++;
                priorityMessageStrategy = this.LJIIL;
            }
        } else {
            PublicScreenMessageMonitor publicScreenMessageMonitor4 = PublicScreenMessageMonitor.LIZ;
            PublicScreenMessageMonitor.LJIJJLI().LIZJ++;
            AFLambdaS330S0000000_32 log2 = AFLambdaS330S0000000_32.get$arr$(343);
            Intrinsics.checkNotNullParameter(log2, "log");
            priorityMessageStrategy = this.LJIILJJIL;
        }
        this.LJIILL = priorityMessageStrategy;
    }

    @Override // X.InterfaceC1589700rMT
    public final void LJII(Function1<? super AbstractC1587520rIx<?>, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Iterator<AbstractC1587520rIx<?>> it = this.LJIIJ.LJFF(predicate).iterator();
        while (it.hasNext()) {
            LJIIZILJ(it.next());
        }
        Iterator it2 = ((ArrayList) C1590170rNE.LIZLLL(this.LJFF, predicate)).iterator();
        while (it2.hasNext()) {
            LJIIZILJ((AbstractC1587520rIx) it2.next());
        }
        Iterator<T> it3 = this.LJIJI.LJFF(predicate).iterator();
        while (it3.hasNext()) {
            LJIIZILJ((AbstractC1587520rIx) it3.next());
        }
    }

    @Override // X.InterfaceC1589700rMT
    public final List<AbstractC1587520rIx<?>> LJI(C1590140rNB updateInfo) {
        Intrinsics.checkNotNullParameter(updateInfo, "updateInfo");
        if (!this.LJII) {
            this.LJIJI.LJ(new ALambdaS31S0000100_32(System.currentTimeMillis() - 10000, 6));
        }
        int i = 0;
        if ((!((ArrayDeque) this.LJIIZILJ).isEmpty()) && updateInfo.LIZLLL) {
            ArrayList arrayList = new ArrayList();
            int size = ((ArrayDeque) this.LJIIZILJ).size();
            while (i < size) {
                Object objPoll = ((ArrayDeque) this.LJIIZILJ).poll();
                if (objPoll != null) {
                    arrayList.add(objPoll);
                }
                i++;
            }
            return arrayList;
        }
        if (!((ArrayDeque) this.LJIJ).isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            int iMin = Math.min(updateInfo.LIZIZ, ((ArrayDeque) this.LJIJ).size());
            while (i < iMin) {
                Object objPoll2 = ((ArrayDeque) this.LJIJ).poll();
                if (objPoll2 != null) {
                    arrayList2.add(objPoll2);
                }
                i++;
            }
            return arrayList2;
        }
        int iMin2 = Math.min(updateInfo.LIZIZ, ((ArrayDeque) this.LJFF).size());
        int iMin3 = Math.min(updateInfo.LIZIZ - iMin2, this.LJIIJ.size());
        int iMin4 = Math.min(updateInfo.LIZJ, this.LJIJI.size());
        ArrayList arrayList3 = new ArrayList();
        if (iMin3 > 0) {
            int i2 = 0;
            do {
                AbstractC1587520rIx<?> abstractC1587520rIxLIZJ = this.LJIIJ.LIZJ(this.LJIILL, false);
                if (abstractC1587520rIxLIZJ != null) {
                    arrayList3.add(abstractC1587520rIxLIZJ);
                }
                i2++;
            } while (i2 < iMin3);
        }
        if (iMin2 > 0) {
            int i3 = 0;
            do {
                Object objPoll3 = ((ArrayDeque) this.LJFF).poll();
                if (objPoll3 != null) {
                    arrayList3.add(objPoll3);
                }
                i3++;
            } while (i3 < iMin2);
        }
        if (iMin4 > 0) {
            int i4 = 0;
            do {
                AbstractC1587520rIx<?> abstractC1587520rIxLIZJ2 = this.LJIJI.LIZJ(this.LJIILLIIL, false);
                if (abstractC1587520rIxLIZJ2 != null) {
                    arrayList3.add(abstractC1587520rIxLIZJ2);
                }
                i4++;
            } while (i4 < iMin4);
        }
        return arrayList3;
    }

    @Override // X.InterfaceC1589700rMT
    public final void LJFF(AbstractC1587520rIx<?> message, boolean z, boolean z2) {
        IRoomMessage iRoomMessage;
        Intrinsics.checkNotNullParameter(message, "message");
        if (AbstractC1590110rN8.LJIILIIL(message)) {
            ((ArrayDeque) this.LJIIZILJ).add(message);
        } else if (AbstractC1590110rN8.LJIILJJIL(message)) {
            ((ArrayDeque) this.LJIJ).add(message);
        } else if (z) {
            this.LJIJI.LIZLLL(this.LIZLLL, message, new ALambdaS969S0100000_32(this, 91));
        } else if (z2) {
            C1590170rNE.LIZ(this.LJFF, this.LIZJ, message, new ALambdaS969S0100000_32(this, 92));
        } else {
            T t2 = message.LIZIZ;
            if (t2 instanceof IRoomMessage) {
                iRoomMessage = (IRoomMessage) t2;
            } else {
                iRoomMessage = null;
            }
            if (iRoomMessage != null && TextUtils.equals(iRoomMessage.getBizScene(), "auction_msg")) {
                C1590170rNE.LIZ(this.LJFF, this.LIZJ, message, new ALambdaS969S0100000_32(this, 93));
            } else {
                this.LJIIJ.LIZLLL(this.LIZJ, message, new ALambdaS969S0100000_32(this, 94));
            }
        }
        message.LJIJJ = System.nanoTime();
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0rNh, com.bytedance.android.livesdk.interactivity.publicscreen.strategy.queueutils.PriorityMessageStrategy] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0rNg] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0rNd] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0rNe] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0rNf] */
    public MultiQueueWaitMessageBufferV2(int i, int i2, IRoom room, boolean z) {
        boolean z2;
        InterfaceC1590130rNA foldComposePriorityQueue;
        Intrinsics.checkNotNullParameter(room, "room");
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = z;
        this.LJFF = new ArrayDeque();
        final C1590390rNa c1590390rNaLJIIIIZZ = PublicScreenABHelper.LJIIIIZZ(z);
        if (PublicScreenABHelper.LJIIIIZZ(z).LJFF && PublicScreenABHelper.LJIIIIZZ(z).LJI) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.LJI = z2;
        this.LJII = PublicScreenABHelper.LJIIIIZZ(z).LJFF;
        ChatAlignStreamConfig value = C1590350rNW.LIZ.getValue();
        this.LJIIJJI = new PriorityMessageStrategy(c1590390rNaLJIIIIZZ) { // from class: X.0rNd
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c1590390rNaLJIIIIZZ);
                Intrinsics.checkNotNullParameter(c1590390rNaLJIIIIZZ, "config");
            }

            @Override // com.bytedance.android.livesdk.interactivity.publicscreen.strategy.queueutils.PriorityMessageStrategy
            public final void LIZ(Queue<AbstractC1587520rIx<?>> highQueue, Queue<AbstractC1587520rIx<?>> midQueue, Queue<AbstractC1587520rIx<?>> lowQueue, Queue<AbstractC1587520rIx<?>> targetBuffer) {
                Intrinsics.checkNotNullParameter(highQueue, "highQueue");
                Intrinsics.checkNotNullParameter(midQueue, "midQueue");
                Intrinsics.checkNotNullParameter(lowQueue, "lowQueue");
                Intrinsics.checkNotNullParameter(targetBuffer, "targetBuffer");
                ArrayDeque arrayDeque = (ArrayDeque) midQueue;
                ArrayDeque arrayDeque2 = (ArrayDeque) lowQueue;
                int iMin = Math.min(highQueue.size() + arrayDeque.size() + arrayDeque2.size(), 5);
                for (int i3 = 0; i3 < iMin; i3++) {
                    ((ArrayDeque) targetBuffer).add(((Queue) ComparisonsKt___ComparisonsKt.minOf(highQueue, arrayDeque, arrayDeque2, ScrollComposePriorityQueue.LJI)).poll());
                }
            }
        };
        this.LJIIL = new PriorityMessageStrategy(c1590390rNaLJIIIIZZ) { // from class: X.0rNe
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c1590390rNaLJIIIIZZ);
                Intrinsics.checkNotNullParameter(c1590390rNaLJIIIIZZ, "config");
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.android.livesdk.interactivity.publicscreen.strategy.queueutils.PriorityMessageStrategy
            public final void LIZ(Queue<AbstractC1587520rIx<?>> highQueue, Queue<AbstractC1587520rIx<?>> midQueue, Queue<AbstractC1587520rIx<?>> lowQueue, Queue<AbstractC1587520rIx<?>> targetBuffer) {
                Intrinsics.checkNotNullParameter(highQueue, "highQueue");
                Intrinsics.checkNotNullParameter(midQueue, "midQueue");
                Intrinsics.checkNotNullParameter(lowQueue, "lowQueue");
                Intrinsics.checkNotNullParameter(targetBuffer, "targetBuffer");
                ArrayDeque arrayDeque = (ArrayDeque) midQueue;
                ArrayDeque arrayDeque2 = (ArrayDeque) lowQueue;
                int i3 = 0;
                if (highQueue.size() + arrayDeque.size() + arrayDeque2.size() <= 5) {
                    int size = highQueue.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        this.LIZIZ.add(highQueue.poll());
                    }
                    int size2 = arrayDeque.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        this.LIZIZ.add(arrayDeque.poll());
                    }
                    int size3 = arrayDeque2.size();
                    while (i3 < size3) {
                        this.LIZIZ.add(arrayDeque2.poll());
                        i3++;
                    }
                } else {
                    int i6 = this.LIZ.LIZIZ;
                    int size4 = arrayDeque.size() + arrayDeque2.size();
                    int iMin = Math.min(i6, highQueue.size());
                    for (int i7 = 0; i7 < iMin; i7++) {
                        this.LIZIZ.add(highQueue.poll());
                    }
                    int iMin2 = Math.min(5 - this.LIZIZ.size(), size4);
                    for (int i8 = 0; i8 < iMin2; i8++) {
                        this.LIZIZ.add(((Queue) ComparisonsKt___ComparisonsKt.minOf(arrayDeque, arrayDeque2, ScrollComposePriorityQueue.LJI)).poll());
                    }
                    int iMin3 = Math.min(5 - this.LIZIZ.size(), highQueue.size());
                    while (i3 < iMin3) {
                        this.LIZIZ.add(highQueue.poll());
                        i3++;
                    }
                }
                while (!this.LIZIZ.isEmpty()) {
                    ((ArrayDeque) targetBuffer).add(this.LIZIZ.poll());
                }
                this.LIZIZ.clear();
            }
        };
        this.LJIILIIL = new PriorityMessageStrategy(c1590390rNaLJIIIIZZ) { // from class: X.0rNf
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c1590390rNaLJIIIIZZ);
                Intrinsics.checkNotNullParameter(c1590390rNaLJIIIIZZ, "config");
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.android.livesdk.interactivity.publicscreen.strategy.queueutils.PriorityMessageStrategy
            public final void LIZ(Queue<AbstractC1587520rIx<?>> highQueue, Queue<AbstractC1587520rIx<?>> midQueue, Queue<AbstractC1587520rIx<?>> lowQueue, Queue<AbstractC1587520rIx<?>> targetBuffer) {
                Intrinsics.checkNotNullParameter(highQueue, "highQueue");
                Intrinsics.checkNotNullParameter(midQueue, "midQueue");
                Intrinsics.checkNotNullParameter(lowQueue, "lowQueue");
                Intrinsics.checkNotNullParameter(targetBuffer, "targetBuffer");
                ArrayDeque arrayDeque = (ArrayDeque) lowQueue;
                int iMin = Math.min(arrayDeque.size(), this.LIZ.LIZLLL);
                for (int i3 = 0; i3 < iMin; i3++) {
                    this.LIZIZ.add(arrayDeque.poll());
                }
                ArrayDeque arrayDeque2 = (ArrayDeque) midQueue;
                int iMin2 = Math.min(5 - this.LIZIZ.size(), highQueue.size() + arrayDeque2.size());
                for (int i4 = 0; i4 < iMin2; i4++) {
                    this.LIZIZ.add(((Queue) ComparisonsKt___ComparisonsKt.minOf((ArrayDeque) highQueue, arrayDeque2, (Comparator<? super ArrayDeque>) ScrollComposePriorityQueue.LJI)).poll());
                }
                while (!this.LIZIZ.isEmpty()) {
                    ((ArrayDeque) targetBuffer).add(this.LIZIZ.poll());
                }
                this.LIZIZ.clear();
            }
        };
        ?? r0 = new PriorityMessageStrategy(c1590390rNaLJIIIIZZ) { // from class: X.0rNh
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c1590390rNaLJIIIIZZ);
                Intrinsics.checkNotNullParameter(c1590390rNaLJIIIIZZ, "config");
            }

            @Override // com.bytedance.android.livesdk.interactivity.publicscreen.strategy.queueutils.PriorityMessageStrategy
            public final void LIZ(Queue<AbstractC1587520rIx<?>> highQueue, Queue<AbstractC1587520rIx<?>> midQueue, Queue<AbstractC1587520rIx<?>> lowQueue, Queue<AbstractC1587520rIx<?>> targetBuffer) {
                Intrinsics.checkNotNullParameter(highQueue, "highQueue");
                Intrinsics.checkNotNullParameter(midQueue, "midQueue");
                Intrinsics.checkNotNullParameter(lowQueue, "lowQueue");
                Intrinsics.checkNotNullParameter(targetBuffer, "targetBuffer");
                int iMin = Math.min(lowQueue.size(), this.LIZ.LIZLLL);
                for (int i3 = 0; i3 < iMin; i3++) {
                    this.LIZIZ.add(lowQueue.poll());
                }
                int iMin2 = Math.min(this.LIZ.LIZIZ, highQueue.size());
                for (int i4 = 0; i4 < iMin2; i4++) {
                    this.LIZIZ.add(highQueue.poll());
                }
                int iMin3 = Math.min(midQueue.size(), 5 - this.LIZIZ.size());
                for (int i5 = 0; i5 < iMin3; i5++) {
                    this.LIZIZ.add(midQueue.poll());
                }
                int iMin4 = Math.min(highQueue.size(), 5 - this.LIZIZ.size());
                for (int i6 = 0; i6 < iMin4; i6++) {
                    this.LIZIZ.add(highQueue.poll());
                }
                while (!this.LIZIZ.isEmpty()) {
                    targetBuffer.add(this.LIZIZ.poll());
                }
                this.LIZIZ.clear();
            }
        };
        this.LJIILJJIL = r0;
        this.LJIILL = r0;
        this.LJIILLIIL = new PriorityMessageStrategy(c1590390rNaLJIIIIZZ) { // from class: X.0rNg
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c1590390rNaLJIIIIZZ);
                Intrinsics.checkNotNullParameter(c1590390rNaLJIIIIZZ, "config");
            }

            @Override // com.bytedance.android.livesdk.interactivity.publicscreen.strategy.queueutils.PriorityMessageStrategy
            public final void LIZ(Queue<AbstractC1587520rIx<?>> highQueue, Queue<AbstractC1587520rIx<?>> midQueue, Queue<AbstractC1587520rIx<?>> lowQueue, Queue<AbstractC1587520rIx<?>> targetBuffer) {
                Intrinsics.checkNotNullParameter(highQueue, "highQueue");
                Intrinsics.checkNotNullParameter(midQueue, "midQueue");
                Intrinsics.checkNotNullParameter(lowQueue, "lowQueue");
                Intrinsics.checkNotNullParameter(targetBuffer, "targetBuffer");
                int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(highQueue.size(), this.LIZ.LJ);
                for (int i3 = 0; i3 < iCoerceAtMost; i3++) {
                    this.LIZIZ.add(highQueue.poll());
                }
                int iMin = Math.min(5 - this.LIZIZ.size(), midQueue.size());
                for (int i4 = 0; i4 < iMin; i4++) {
                    this.LIZIZ.add(midQueue.poll());
                }
                int iMin2 = Math.min(highQueue.size(), 5 - this.LIZIZ.size());
                for (int i5 = 0; i5 < iMin2; i5++) {
                    this.LIZIZ.add(highQueue.poll());
                }
                while (!this.LIZIZ.isEmpty()) {
                    targetBuffer.add(this.LIZIZ.poll());
                }
                this.LIZIZ.clear();
            }
        };
        this.LJIIZILJ = new ArrayDeque();
        this.LJIJ = new ArrayDeque();
        if (z2) {
            foldComposePriorityQueue = new FoldComposePriorityQueue();
        } else {
            foldComposePriorityQueue = new InterfaceC1590130rNA() { // from class: X.0rN9
                public final Queue<AbstractC1587520rIx<?>> LIZ = new ArrayDeque();

                @Override // X.InterfaceC1590130rNA
                public final void clear() {
                    ((ArrayDeque) this.LIZ).clear();
                }

                @Override // X.InterfaceC1590130rNA
                public final int size() {
                    return ((ArrayDeque) this.LIZ).size();
                }

                @Override // X.InterfaceC1590130rNA
                public final List<AbstractC1587520rIx<?>> LJ(Function1<? super AbstractC1587520rIx<?>, Boolean> predicate) {
                    Intrinsics.checkNotNullParameter(predicate, "predicate");
                    return C1590170rNE.LIZJ(this.LIZ, predicate);
                }

                @Override // X.InterfaceC1590130rNA
                public final List<AbstractC1587520rIx<?>> LJFF(Function1<? super AbstractC1587520rIx<?>, Boolean> predicate) {
                    Intrinsics.checkNotNullParameter(predicate, "predicate");
                    return C1590170rNE.LIZLLL(this.LIZ, predicate);
                }

                @Override // X.InterfaceC1590130rNA
                public final AbstractC1587520rIx<?> LIZIZ(Function1<? super AbstractC1587520rIx<?>, Boolean> predicate) {
                    Object next;
                    Intrinsics.checkNotNullParameter(predicate, "predicate");
                    Iterator it = ((ArrayDeque) this.LIZ).iterator();
                    while (true) {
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
                    return (AbstractC1587520rIx) next;
                }

                @Override // X.InterfaceC1590130rNA
                public final AbstractC1587520rIx<?> LIZJ(PriorityMessageStrategy priorityMessageStrategy, boolean z3) {
                    return (AbstractC1587520rIx) ((ArrayDeque) this.LIZ).poll();
                }

                @Override // X.InterfaceC1590130rNA
                public final void LIZLLL(int i3, AbstractC1587520rIx<?> data, Function2<? super AbstractC1587520rIx<?>, ? super List<? extends AbstractC1587520rIx<?>>, Unit> callback) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    C1590170rNE.LIZ(this.LIZ, i3, data, callback);
                }
            };
        }
        this.LJIJI = foldComposePriorityQueue;
        if (!z && value.LIZ) {
            this.LJIIIZ = new C1590360rNX(value);
            IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
            this.LJIIIIZZ = iInteractivityInjectService != null ? iInteractivityInjectService.subscribeSEITimePair(room.getRoomId(), new ALambdaS916S0100000_32(this, 853)) : null;
        } else {
            this.LJIIIZ = null;
        }
        this.LJIIJ = new ScrollComposePriorityQueue(z2, this.LJIIIZ);
    }
}
