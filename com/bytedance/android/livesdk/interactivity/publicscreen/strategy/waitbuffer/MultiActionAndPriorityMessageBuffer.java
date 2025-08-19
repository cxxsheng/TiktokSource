package com.bytedance.android.livesdk.interactivity.publicscreen.strategy.waitbuffer;

import X.AbstractC1587520rIx;
import X.AbstractC1590110rN8;
import X.C1589840rMh;
import X.C1590140rNB;
import X.C1590160rND;
import X.C1590170rNE;
import X.C1590200rNH;
import X.C1590270rNO;
import X.C1590300rNR;
import X.C1590310rNS;
import X.C1590320rNT;
import X.C1590350rNW;
import X.C1590360rNX;
import X.C1590400rNb;
import X.InterfaceC1162204Zt;
import Y.AComparatorS83S0000000_32;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.interactivity.ChatAlignStreamConfig;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageAction;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageHeatState;
import com.bytedance.android.livesdk.interactivity.publicscreen.utils.messageheat.MessageHeatUtil;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class MultiActionAndPriorityMessageBuffer extends AbstractC1590110rN8 {
    public static final Lazy<Set<String>> LJIJJ = LazyKt__LazyJVMKt.lazy((MultiActionAndPriorityMessageBuffer$Companion$deniedMessages$2) new Function0<Set<? extends String>>() { // from class: com.bytedance.android.livesdk.interactivity.publicscreen.strategy.waitbuffer.MultiActionAndPriorityMessageBuffer$Companion$deniedMessages$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Set<? extends String> invoke() {
            List<? extends String> value = new SettingKey<List<? extends String>>() { // from class: X.01jv
                {
                    new ArrayList();
                    new ArrayList();
                }
            }.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return CollectionsKt___CollectionsKt.toSet(value);
        }
    });
    public final boolean LIZJ;
    public final IRoom LIZLLL;
    public final boolean LJ;
    public final Queue<AbstractC1587520rIx<?>> LJFF;
    public final C1590160rND LJI;
    public final C1590160rND LJII;
    public final C1590160rND LJIIIIZZ;
    public final int LJIIIZ;
    public final List<C1590160rND> LJIIJ;
    public InterfaceC1162204Zt<? extends PSMessageHeatState> LJIIJJI;
    public final Queue<AbstractC1587520rIx<?>> LJIIL;
    public final Queue<AbstractC1587520rIx<?>> LJIILIIL;
    public final Queue<AbstractC1587520rIx<?>> LJIILJJIL;
    public final Queue<AbstractC1587520rIx<?>> LJIILL;
    public final boolean LJIILLIIL;
    public final ChatAlignStreamConfig LJIIZILJ;
    public C1590360rNX LJIJ;
    public Disposable LJIJI;

    @Override // X.InterfaceC1589700rMT
    public final int LIZIZ() {
        if (this.LIZJ) {
            return 0;
        }
        return ((ArrayDeque) this.LJIIL).size();
    }

    @Override // X.InterfaceC1589700rMT
    public final int LJIIJ() {
        if (this.LIZJ) {
            return 0;
        }
        return ((ArrayDeque) this.LJIILIIL).size();
    }

    @Override // X.InterfaceC1589700rMT
    public final void onUnload() {
        Disposable disposable = this.LJIJI;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJIJI = null;
    }

    public final PSMessageHeatState LJIJ() {
        PSMessageHeatState value;
        InterfaceC1162204Zt<? extends PSMessageHeatState> interfaceC1162204Zt = this.LJIIJJI;
        if (interfaceC1162204Zt == null || (value = interfaceC1162204Zt.getValue()) == null) {
            ALogger.e("TAG", "state from heat source is null, use default state.");
            return PSMessageHeatState.NORMAL;
        }
        return value;
    }

    @Override // X.InterfaceC1589700rMT
    public final boolean LJIIIIZZ() {
        if (!(!((ArrayDeque) this.LJFF).isEmpty()) && !(!((ArrayDeque) this.LJIILJJIL).isEmpty())) {
            for (Object obj : this.LJIIJ) {
                if (((C1590160rND) obj).LIZ(LJIJ()) > 0) {
                    if (obj == null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1589700rMT
    public final int LJIIJJI() {
        Iterator<T> it = this.LJIIJ.iterator();
        int iLIZ = 0;
        while (it.hasNext()) {
            iLIZ += ((C1590160rND) it.next()).LIZ(LJIJ());
        }
        return ((ArrayDeque) this.LJIILJJIL).size() + ((ArrayDeque) this.LJFF).size() + iLIZ;
    }

    @Override // X.InterfaceC1589700rMT
    public final long LJIIL() {
        long jLongValue;
        Long lLJIIZILJ;
        if (((ArrayDeque) this.LJIILJJIL).isEmpty()) {
            LJIJJ(false);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        AbstractC1587520rIx abstractC1587520rIx = (AbstractC1587520rIx) ((ArrayDeque) this.LJIILJJIL).peek();
        if (abstractC1587520rIx != null && (lLJIIZILJ = abstractC1587520rIx.LJIIZILJ()) != null) {
            jLongValue = lLJIIZILJ.longValue();
        } else {
            jLongValue = jCurrentTimeMillis;
        }
        return jCurrentTimeMillis - jLongValue;
    }

    @Override // X.InterfaceC1589700rMT
    public final void clearAll() {
        Iterator<T> it = this.LJIIJ.iterator();
        while (it.hasNext()) {
            Iterator<T> it2 = ((C1590160rND) it.next()).LJII.iterator();
            while (it2.hasNext()) {
                ((C1590270rNO) it2.next()).clear();
            }
        }
        ((ArrayDeque) this.LJIILJJIL).clear();
        ((ArrayDeque) this.LJIILL).clear();
    }

    @Override // X.AbstractC1590110rN8, X.InterfaceC1589700rMT
    public final void onLoad() {
        Disposable disposableSubscribeSEITimePair;
        long roomId;
        if (!this.LIZJ && this.LJIIZILJ.enable) {
            ChatAlignStreamConfig chatDelayConfig = this.LJIIZILJ;
            Intrinsics.checkNotNullExpressionValue(chatDelayConfig, "chatDelayConfig");
            this.LJIJ = new C1590360rNX(chatDelayConfig);
            IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
            if (iInteractivityInjectService != null) {
                IRoom iRoom = this.LIZLLL;
                if (iRoom != null) {
                    roomId = iRoom.getRoomId();
                } else {
                    roomId = 0;
                }
                disposableSubscribeSEITimePair = iInteractivityInjectService.subscribeSEITimePair(roomId, new ALambdaS916S0100000_32(this, 852));
            } else {
                disposableSubscribeSEITimePair = null;
            }
            this.LJIJI = disposableSubscribeSEITimePair;
        }
    }

    @Override // X.InterfaceC1589700rMT
    public final int LJ() {
        int size = 0;
        for (C1590160rND c1590160rND : this.LJIIJ) {
            size += c1590160rND.LJ.size() + c1590160rND.LJFF.size() + c1590160rND.LJI.size();
        }
        return ((ArrayDeque) this.LJFF).size() + ((ArrayDeque) this.LJIILJJIL).size() + ((ArrayDeque) this.LJIILL).size() + size;
    }

    @Override // X.InterfaceC1589700rMT
    public final void LJIIIZ(long j) {
        C1590360rNX c1590360rNX = this.LJIJ;
        if (c1590360rNX != null) {
            c1590360rNX.LIZLLL = j;
        }
    }

    @Override // X.InterfaceC1589700rMT
    public final void LIZJ(Function1<? super AbstractC1587520rIx<?>, Unit> operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        Iterator it = ((ArrayDeque) this.LJFF).iterator();
        while (it.hasNext()) {
            operation.invoke(it.next());
        }
        for (C1590160rND c1590160rND : this.LJIIJ) {
            c1590160rND.getClass();
            Iterator<T> it2 = c1590160rND.LJII.iterator();
            while (it2.hasNext()) {
                Iterator<AbstractC1587520rIx<?>> it3 = ((C1590270rNO) it2.next()).iterator();
                while (it3.hasNext()) {
                    operation.invoke(it3.next());
                }
            }
        }
        Iterator it4 = ((ArrayDeque) this.LJIILJJIL).iterator();
        while (it4.hasNext()) {
            operation.invoke(it4.next());
        }
    }

    @Override // X.InterfaceC1589700rMT
    public final List<AbstractC1587520rIx<?>> LJI(C1590140rNB updateInfo) {
        Intrinsics.checkNotNullParameter(updateInfo, "updateInfo");
        int i = updateInfo.LIZIZ;
        if (i <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("wrong scroll message size: ");
            sb.append(i);
            ALogger.e("MessageHeatStrategyLogger", StringBuilderCache.release(sb));
        }
        ArrayList arrayList = new ArrayList();
        if ((!((ArrayDeque) this.LJIIL).isEmpty()) && updateInfo.LIZLLL) {
            Queue<AbstractC1587520rIx<?>> queue = this.LJIIL;
            C1590170rNE.LIZIZ(((ArrayDeque) queue).size(), arrayList, queue);
            return arrayList;
        }
        if (!((ArrayDeque) this.LJIILIIL).isEmpty()) {
            C1590170rNE.LIZIZ(updateInfo.LIZIZ, arrayList, this.LJIILIIL);
            return arrayList;
        }
        C1590170rNE.LIZIZ(updateInfo.LIZIZ, arrayList, this.LJFF);
        LJIJI(updateInfo.LIZIZ - arrayList.size(), arrayList, false);
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS83S0000000_32(7));
        }
        LJIJI(updateInfo.LIZJ, arrayList, true);
        return arrayList;
    }

    public final void LJIJJ(boolean z) {
        Queue<AbstractC1587520rIx<?>> queue;
        if (z) {
            queue = this.LJIILL;
        } else {
            queue = this.LJIILJJIL;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.LJIIJ.iterator();
        while (it.hasNext()) {
            ((C1590160rND) it.next()).LIZIZ(LJIJ(), arrayList, z);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((AbstractC1587520rIx) it2.next()).LJIIZILJ = Boolean.valueOf(z);
        }
        if (!z && arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS83S0000000_32(8));
        }
        PSMessageHeatState heatState = LJIJ();
        Intrinsics.checkNotNullParameter(heatState, "heatState");
        queue.addAll(arrayList);
    }

    @Override // X.InterfaceC1589700rMT
    public final AbstractC1587520rIx<?> LIZ(Function1<? super AbstractC1587520rIx<?>, Boolean> predicate) {
        Object next;
        Object next2;
        Object next3;
        AbstractC1587520rIx<?> next4;
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Iterator it = ((ArrayDeque) this.LJIILJJIL).iterator();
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
        AbstractC1587520rIx<?> abstractC1587520rIx = (AbstractC1587520rIx) next;
        if (abstractC1587520rIx == null) {
            Iterator it2 = ((ArrayDeque) this.LJIILL).iterator();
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
            abstractC1587520rIx = (AbstractC1587520rIx) next2;
            if (abstractC1587520rIx == null) {
                Iterator it3 = ((ArrayDeque) this.LJFF).iterator();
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
                abstractC1587520rIx = (AbstractC1587520rIx) next3;
                if (abstractC1587520rIx == null) {
                    for (C1590160rND c1590160rND : this.LJIIJ) {
                        c1590160rND.getClass();
                        Iterator<T> it4 = c1590160rND.LJII.iterator();
                        while (it4.hasNext()) {
                            Iterator<AbstractC1587520rIx<?>> it5 = ((C1590270rNO) it4.next()).iterator();
                            while (true) {
                                if (it5.hasNext()) {
                                    next4 = it5.next();
                                    if (predicate.invoke(next4).booleanValue()) {
                                        break;
                                    }
                                } else {
                                    next4 = null;
                                    break;
                                }
                            }
                            AbstractC1587520rIx<?> abstractC1587520rIx2 = next4;
                            if (abstractC1587520rIx2 != null) {
                                return abstractC1587520rIx2;
                            }
                        }
                    }
                    return null;
                }
            }
        }
        return abstractC1587520rIx;
    }

    @Override // X.InterfaceC1589700rMT
    public final void LJII(Function1<? super AbstractC1587520rIx<?>, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Iterator it = ((ArrayList) C1590170rNE.LIZLLL(this.LJFF, predicate)).iterator();
        while (it.hasNext()) {
            LJIIZILJ((AbstractC1587520rIx) it.next());
        }
        Iterator it2 = ((ArrayList) C1590170rNE.LIZLLL(this.LJIILJJIL, predicate)).iterator();
        while (it2.hasNext()) {
            LJIIZILJ((AbstractC1587520rIx) it2.next());
        }
        Iterator it3 = ((ArrayList) C1590170rNE.LIZLLL(this.LJIILL, predicate)).iterator();
        while (it3.hasNext()) {
            LJIIZILJ((AbstractC1587520rIx) it3.next());
        }
        for (C1590160rND c1590160rND : this.LJIIJ) {
            c1590160rND.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it4 = c1590160rND.LJII.iterator();
            while (it4.hasNext()) {
                arrayList.addAll(C1590170rNE.LIZLLL((C1590270rNO) it4.next(), predicate));
            }
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                LJIIZILJ((AbstractC1587520rIx) it5.next());
            }
        }
    }

    public final void LJIJI(int i, List<AbstractC1587520rIx<?>> pollList, boolean z) {
        Queue<AbstractC1587520rIx<?>> queue;
        if (z) {
            queue = this.LJIILL;
        } else {
            queue = this.LJIILJJIL;
        }
        if (queue.size() < i) {
            LJIJJ(z);
        }
        if (!z) {
            C1590360rNX c1590360rNX = this.LJIJ;
            if (c1590360rNX != null && (!c1590360rNX.LJ)) {
                Intrinsics.checkNotNullParameter(pollList, "pollList");
                for (int i2 = 0; i2 < i; i2++) {
                    AbstractC1587520rIx<?> abstractC1587520rIxLIZ = c1590360rNX.LIZ(queue);
                    if (abstractC1587520rIxLIZ != null) {
                        ((ArrayList) pollList).add(abstractC1587520rIxLIZ);
                    }
                }
                return;
            }
        }
        C1590170rNE.LIZIZ(i, pollList, queue);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0052, code lost:
    
        r8.LJJII = com.bytedance.android.livesdk.interactivity.api.entity.PSMessageAction.SYSTEM;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0187  */
    @Override // X.InterfaceC1589700rMT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(X.AbstractC1587520rIx<?> r8, boolean r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.publicscreen.strategy.waitbuffer.MultiActionAndPriorityMessageBuffer.LJFF(X.0rIx, boolean, boolean):void");
    }

    public MultiActionAndPriorityMessageBuffer(C1590400rNb messageHeatStrategy, C1590310rNS messageBufferSizeConfig, boolean z, IRoom iRoom) {
        Intrinsics.checkNotNullParameter(messageHeatStrategy, "messageHeatStrategy");
        Intrinsics.checkNotNullParameter(messageBufferSizeConfig, "messageBufferSizeConfig");
        this.LIZJ = z;
        this.LIZLLL = iRoom;
        Boolean value = new SettingKey<Boolean>() { // from class: X.082F
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.LJ = value.booleanValue();
        this.LJFF = new ArrayDeque();
        PSMessageAction pSMessageAction = PSMessageAction.CHAT;
        Lazy lazy = MessageHeatUtil.LIZ;
        C1589840rMh c1589840rMh = new C1589840rMh(new C1590200rNH(MessageHeatUtil.LIZJ().LJFF()), new C1590200rNH(MessageHeatUtil.LIZJ().LJIIIIZZ()), new C1590200rNH(MessageHeatUtil.LIZJ().LIZJ()));
        C1590200rNH c1590200rNH = MessageHeatUtil.LIZJ;
        C1590160rND c1590160rND = new C1590160rND(pSMessageAction, new C1590300rNR(c1589840rMh, new C1589840rMh(c1590200rNH, c1590200rNH, c1590200rNH), new C1590320rNT(messageBufferSizeConfig.LIZJ(), messageBufferSizeConfig.LJIIIIZZ(), messageBufferSizeConfig.LJFF())), this.LIZIZ, messageHeatStrategy.LIZIZ);
        this.LJI = c1590160rND;
        C1590160rND c1590160rND2 = new C1590160rND(PSMessageAction.BUSINESS, new C1590300rNR(new C1589840rMh(new C1590200rNH(MessageHeatUtil.LIZJ().LJ()), new C1590200rNH(MessageHeatUtil.LIZJ().LJII()), new C1590200rNH(MessageHeatUtil.LIZJ().LIZIZ())), new C1589840rMh(new C1590200rNH(MessageHeatUtil.LIZ().LIZLLL()), new C1590200rNH(MessageHeatUtil.LIZ().LJFF()), new C1590200rNH(MessageHeatUtil.LIZ().LIZIZ())), new C1590320rNT(messageBufferSizeConfig.LIZIZ(), messageBufferSizeConfig.LJII(), messageBufferSizeConfig.LJ())), this.LIZIZ, messageHeatStrategy.LIZIZ);
        this.LJII = c1590160rND2;
        C1590160rND c1590160rND3 = new C1590160rND(PSMessageAction.BASIC, new C1590300rNR(new C1589840rMh(new C1590200rNH(MessageHeatUtil.LIZJ().LIZLLL()), new C1590200rNH(MessageHeatUtil.LIZJ().LJI()), new C1590200rNH(MessageHeatUtil.LIZJ().LIZ())), new C1589840rMh(new C1590200rNH(MessageHeatUtil.LIZ().LIZJ()), new C1590200rNH(MessageHeatUtil.LIZ().LJ()), new C1590200rNH(MessageHeatUtil.LIZ().LIZ())), new C1590320rNT(messageBufferSizeConfig.LIZ(), messageBufferSizeConfig.LJI(), messageBufferSizeConfig.LIZLLL())), this.LIZIZ, messageHeatStrategy.LIZIZ);
        this.LJIIIIZZ = c1590160rND3;
        this.LJIIIZ = messageBufferSizeConfig.LJIIIZ();
        this.LJIIJ = CollectionsKt__CollectionsKt.listOf((Object[]) new C1590160rND[]{c1590160rND, c1590160rND2, c1590160rND3});
        this.LJIIL = new ArrayDeque();
        this.LJIILIIL = new ArrayDeque();
        this.LJIILJJIL = new ArrayDeque();
        this.LJIILL = new ArrayDeque();
        this.LJIILLIIL = messageHeatStrategy.LIZJ;
        this.LJIIZILJ = C1590350rNW.LIZ.getValue();
    }
}
