package com.bytedance.android.live.messagewindow.framework.process.card;

import X.AbstractC1625090sHY;
import X.AbstractC1625690sIW;
import X.C07YS;
import X.C07YY;
import X.C1414400mnj;
import X.C1623620sFB;
import X.C1623960sFj;
import X.C1625580sIL;
import X.C1625600sIN;
import X.C1625610sIO;
import X.C1625620sIP;
import X.C1625630sIQ;
import X.C1625640sIR;
import X.C1625650sIS;
import X.C1625800sIh;
import X.C1625860sIn;
import X.C1637570sbg;
import X.C945080aal;
import X.InterfaceC1623880sFb;
import X.InterfaceC1623900sFd;
import X.InterfaceC1625070sHW;
import X.InterfaceC1625280sHr;
import X.InterfaceC1625470sIA;
import X.InterfaceC1625560sIJ;
import X.InterfaceC1625570sIK;
import X.InterfaceC1625660sIT;
import X.InterfaceC1625850sIm;
import X.RunnableC1625540sIH;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.room.api.messagewindow.identity.CardTypeAndPriority;
import com.bytedance.android.live.room.api.messagewindow.lifecycle.ICardLifecycle$State;
import com.bytedance.android.live.room.api.messagewindow.monitor.CardAlogParamsBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS255S0300000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes27.dex */
public final class PkPs extends AbstractC1625690sIW {
    public final CardPsId LJ = CardPsId.Pk;
    public Disposable LJFF;
    public RunnableC1625540sIH LJI;
    public boolean LJII;

    @Override // X.AbstractC1625690sIW
    public final CardPsId LIZIZ() {
        return this.LJ;
    }

    public final RunnableC1625540sIH LJI(C1623620sFB c1623620sFB) {
        Disposable disposableSubscribe;
        Observable<ICardLifecycle$State> observableLJIIJ;
        RunnableC1625540sIH runnableC1625540sIH = new RunnableC1625540sIH(this);
        if (C1414400mnj.LIZ.getValue().booleanValue()) {
            if (((AbstractC1625090sHY) c1623620sFB.LIZ).LJ() != ICardLifecycle$State.Hidden && ((AbstractC1625090sHY) c1623620sFB.LIZ).LJ() != ICardLifecycle$State.Destroyed) {
                AbstractC1625090sHY abstractC1625090sHY = (AbstractC1625090sHY) c1623620sFB.LIZ;
                if (abstractC1625090sHY != null && (observableLJIIJ = abstractC1625090sHY.LJIIJ()) != null) {
                    disposableSubscribe = observableLJIIJ.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32((Runnable) runnableC1625540sIH, 49), 35), new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 50), 35));
                } else {
                    disposableSubscribe = null;
                }
                this.LIZLLL = disposableSubscribe;
            } else {
                runnableC1625540sIH.run();
                return runnableC1625540sIH;
            }
        }
        return runnableC1625540sIH;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v120, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v74, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v97, types: [T, java.lang.String] */
    @Override // X.AbstractC1625690sIW
    public final void LIZLLL(InterfaceC1625850sIm<C1625800sIh> chain) {
        Collection collectionLLILLL;
        InterfaceC1625280sHr interfaceC1625280sHr;
        InterfaceC1623900sFd interfaceC1623900sFdMonitor;
        Object second;
        InterfaceC1625560sIJ<InterfaceC1625070sHW> interfaceC1625560sIJLJIILLIIL;
        Object second2;
        Object second3;
        Object second4;
        Object second5;
        Intrinsics.checkNotNullParameter(chain, "chain");
        C1625860sIn c1625860sIn = (C1625860sIn) chain;
        C1625800sIh c1625800sIh = (C1625800sIh) c1625860sIn.LIZ;
        InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB> interfaceC1623880sFbNi = c1625800sIh.LIZ.Ni(c1625800sIh.LIZIZ.getPosition());
        InterfaceC1625470sIA interfaceC1625470sIAScheduler = c1625800sIh.LIZ.scheduler();
        if (interfaceC1623880sFbNi != null) {
            collectionLLILLL = interfaceC1623880sFbNi.LLILLL();
        } else {
            collectionLLILLL = null;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        if (collectionLLILLL != null) {
            Iterator it = collectionLLILLL.iterator();
            while (true) {
                int i = 0;
                if (it == null || !it.hasNext() || 1 == 0) {
                    break;
                }
                C1623620sFB c1623620sFB = (C1623620sFB) it.next();
                InterfaceC1625560sIJ<InterfaceC1625070sHW> interfaceC1625560sIJLJIILLIIL2 = c1625800sIh.LIZIZ.LJIILLIIL();
                if (!(interfaceC1625560sIJLJIILLIIL2 instanceof InterfaceC1625560sIJ) || interfaceC1625560sIJLJIILLIIL2 == null) {
                    interfaceC1625560sIJLJIILLIIL2 = new InterfaceC1625560sIJ<AbstractC1625090sHY>() { // from class: X.0sIG
                        public static final List<CardTypeAndPriority> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new CardTypeAndPriority[]{CardTypeAndPriority.DrawAndGuess, CardTypeAndPriority.WatchVideo, CardTypeAndPriority.AudienceLink, CardTypeAndPriority.VideoTalk});

                        public static boolean LIZJ(AbstractC1625090sHY abstractC1625090sHY) {
                            List<CardTypeAndPriority> list = LIZIZ;
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                            Iterator<T> it2 = list.iterator();
                            while (it2.hasNext()) {
                                arrayList.add(((CardTypeAndPriority) it2.next()).getType());
                            }
                            return CollectionsKt___CollectionsKt.contains(arrayList, abstractC1625090sHY.b);
                        }

                        @Override // X.InterfaceC1625560sIJ
                        public final InterfaceC1625660sIT LIZ(InterfaceC1625070sHW interfaceC1625070sHW, AbstractC1625090sHY winner) {
                            AbstractC1625090sHY us = (AbstractC1625090sHY) interfaceC1625070sHW;
                            Intrinsics.checkNotNullParameter(us, "us");
                            Intrinsics.checkNotNullParameter(winner, "winner");
                            if (us.c <= winner.c && LIZJ(us)) {
                                return C1625650sIS.LIZ;
                            }
                            return C1625640sIR.LIZ;
                        }

                        @Override // X.InterfaceC1625560sIJ
                        public final InterfaceC1625570sIK LIZIZ(AbstractC1625090sHY us, InterfaceC1625070sHW interfaceC1625070sHW) {
                            AbstractC1625090sHY others = (AbstractC1625090sHY) interfaceC1625070sHW;
                            Intrinsics.checkNotNullParameter(us, "us");
                            Intrinsics.checkNotNullParameter(others, "others");
                            if (us.c >= others.c) {
                                return C1625620sIP.LIZ;
                            }
                            if (LIZJ(us)) {
                                return C1625630sIQ.LIZ;
                            }
                            return C1625610sIO.LIZ;
                        }
                    };
                }
                InterfaceC1625570sIK interfaceC1625570sIKLIZIZ = interfaceC1625560sIJLJIILLIIL2.LIZIZ(c1625800sIh.LIZIZ, c1623620sFB.LIZ);
                InterfaceC1623900sFd interfaceC1623900sFdMonitor2 = c1625800sIh.LIZ.monitor();
                if (interfaceC1625570sIKLIZIZ instanceof C1625620sIP) {
                    AbstractC1625090sHY abstractC1625090sHY = (AbstractC1625090sHY) c1623620sFB.LIZ;
                    if (abstractC1625090sHY != null) {
                        interfaceC1625560sIJLJIILLIIL = abstractC1625090sHY.LJIILLIIL();
                    } else {
                        interfaceC1625560sIJLJIILLIIL = null;
                    }
                    if (!(interfaceC1625560sIJLJIILLIIL instanceof InterfaceC1625560sIJ) || interfaceC1625560sIJLJIILLIIL == null) {
                        interfaceC1625560sIJLJIILLIIL = new InterfaceC1625560sIJ<AbstractC1625090sHY>() { // from class: X.0sIG
                            public static final List<CardTypeAndPriority> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new CardTypeAndPriority[]{CardTypeAndPriority.DrawAndGuess, CardTypeAndPriority.WatchVideo, CardTypeAndPriority.AudienceLink, CardTypeAndPriority.VideoTalk});

                            public static boolean LIZJ(AbstractC1625090sHY abstractC1625090sHY2) {
                                List<CardTypeAndPriority> list = LIZIZ;
                                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                                Iterator<T> it2 = list.iterator();
                                while (it2.hasNext()) {
                                    arrayList.add(((CardTypeAndPriority) it2.next()).getType());
                                }
                                return CollectionsKt___CollectionsKt.contains(arrayList, abstractC1625090sHY2.b);
                            }

                            @Override // X.InterfaceC1625560sIJ
                            public final InterfaceC1625660sIT LIZ(InterfaceC1625070sHW interfaceC1625070sHW, AbstractC1625090sHY winner) {
                                AbstractC1625090sHY us = (AbstractC1625090sHY) interfaceC1625070sHW;
                                Intrinsics.checkNotNullParameter(us, "us");
                                Intrinsics.checkNotNullParameter(winner, "winner");
                                if (us.c <= winner.c && LIZJ(us)) {
                                    return C1625650sIS.LIZ;
                                }
                                return C1625640sIR.LIZ;
                            }

                            @Override // X.InterfaceC1625560sIJ
                            public final InterfaceC1625570sIK LIZIZ(AbstractC1625090sHY us, InterfaceC1625070sHW interfaceC1625070sHW) {
                                AbstractC1625090sHY others = (AbstractC1625090sHY) interfaceC1625070sHW;
                                Intrinsics.checkNotNullParameter(us, "us");
                                Intrinsics.checkNotNullParameter(others, "others");
                                if (us.c >= others.c) {
                                    return C1625620sIP.LIZ;
                                }
                                if (LIZJ(us)) {
                                    return C1625630sIQ.LIZ;
                                }
                                return C1625610sIO.LIZ;
                            }
                        };
                    }
                    InterfaceC1625660sIT interfaceC1625660sITLIZ = interfaceC1625560sIJLJIILLIIL.LIZ(c1623620sFB.LIZ, c1625800sIh.LIZIZ);
                    if (interfaceC1625660sITLIZ instanceof C1625640sIR) {
                        if (interfaceC1625470sIAScheduler != null) {
                            interfaceC1625470sIAScheduler.Pb1(new ALambdaS505S0200000_32(c1623620sFB, c1625800sIh, 14));
                        }
                        this.LJI = LJI(c1623620sFB);
                    } else if (!(interfaceC1625660sITLIZ instanceof C1625650sIS)) {
                        if (interfaceC1625660sITLIZ instanceof C1625580sIL) {
                            if (interfaceC1625470sIAScheduler != null) {
                                interfaceC1625470sIAScheduler.Pb1(new ALambdaS255S0300000_32(c1623620sFB, interfaceC1625660sITLIZ, c1625800sIh, 4));
                            }
                            this.LJI = LJI(c1623620sFB);
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(this.LJ.name());
                            sb.append("：onDefeated result is unknown");
                            String strRelease = StringBuilderCache.release(sb);
                            if (interfaceC1623900sFdMonitor2 != null) {
                                CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
                                cardAlogParamsBuilder.LIZJ(strRelease);
                                Pair[] pairArr = {TuplesKt.to("winning card", c1625800sIh.LIZIZ.b), TuplesKt.to("losing card", ((AbstractC1625090sHY) c1623620sFB.LIZ).b)};
                                do {
                                    Pair pair = pairArr[i];
                                    if (pair != null && (second2 = pair.getSecond()) != null) {
                                        cardAlogParamsBuilder.LIZ(second2, (String) pair.getFirst());
                                    }
                                    i++;
                                } while (i < 2);
                                interfaceC1623900sFdMonitor2.LIZ(cardAlogParamsBuilder.LIZIZ());
                            }
                            C07YY c07yyLIZIZ = C1623960sFj.LIZIZ("pk_ps_loser_ondefeat_result_unknown");
                            c07yyLIZIZ.LIZJ = 1000L;
                            c07yyLIZIZ.LIZJ(((AbstractC1625090sHY) c1623620sFB.LIZ).b, "losing_card");
                            c07yyLIZIZ.LIZJ(c1625800sIh.LIZIZ.b, "winning_card");
                            InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
                            if (interfaceC1623900sFdLIZ != null) {
                                interfaceC1623900sFdLIZ.LIZIZ(new C07YS(c07yyLIZIZ));
                            }
                        }
                    }
                } else if (!(interfaceC1625570sIKLIZIZ instanceof C1625630sIQ)) {
                    if (interfaceC1625570sIKLIZIZ instanceof C1625610sIO) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(this.LJ.name());
                        sb2.append("：give up showing");
                        String strRelease2 = StringBuilderCache.release(sb2);
                        if (interfaceC1623900sFdMonitor2 != null) {
                            CardAlogParamsBuilder cardAlogParamsBuilder2 = new CardAlogParamsBuilder();
                            cardAlogParamsBuilder2.LIZJ(strRelease2);
                            Pair[] pairArr2 = {TuplesKt.to("winning card", ((AbstractC1625090sHY) c1623620sFB.LIZ).b), TuplesKt.to("defeated card", c1625800sIh.LIZIZ.b)};
                            int i2 = 0;
                            do {
                                Pair pair2 = pairArr2[i2];
                                if (pair2 != null && (second5 = pair2.getSecond()) != null) {
                                    cardAlogParamsBuilder2.LIZ(second5, (String) pair2.getFirst());
                                }
                                i2++;
                            } while (i2 < 2);
                            interfaceC1623900sFdMonitor2.LIZ(cardAlogParamsBuilder2.LIZIZ());
                        }
                        C07YY c07yyLIZIZ2 = C1623960sFj.LIZIZ("pk_ps_give_up_showing");
                        c07yyLIZIZ2.LIZJ(((AbstractC1625090sHY) c1623620sFB.LIZ).b, "winner_card");
                        c07yyLIZIZ2.LIZJ(c1625800sIh.LIZIZ.b, "losing_card");
                        c07yyLIZIZ2.LIZLLL();
                        InterfaceC1623900sFd interfaceC1623900sFdLIZ2 = C1623960sFj.LIZ();
                        if (interfaceC1623900sFdLIZ2 != null) {
                            interfaceC1623900sFdLIZ2.LIZIZ(new C07YS(c07yyLIZIZ2));
                        }
                        objectRef.element = ((AbstractC1625090sHY) c1623620sFB.LIZ).b.toString();
                    } else if (interfaceC1625570sIKLIZIZ instanceof C1625600sIN) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(this.LJ.name());
                        sb3.append("：fight failed and wait to show");
                        String strRelease3 = StringBuilderCache.release(sb3);
                        if (interfaceC1623900sFdMonitor2 != null) {
                            CardAlogParamsBuilder cardAlogParamsBuilder3 = new CardAlogParamsBuilder();
                            cardAlogParamsBuilder3.LIZJ(strRelease3);
                            Pair[] pairArr3 = {TuplesKt.to("winning card", ((AbstractC1625090sHY) c1623620sFB.LIZ).b), TuplesKt.to("defeated card", c1625800sIh.LIZIZ.b)};
                            int i3 = 0;
                            do {
                                Pair pair3 = pairArr3[i3];
                                if (pair3 != null && (second4 = pair3.getSecond()) != null) {
                                    cardAlogParamsBuilder3.LIZ(second4, (String) pair3.getFirst());
                                }
                                i3++;
                            } while (i3 < 2);
                            interfaceC1623900sFdMonitor2.LIZ(cardAlogParamsBuilder3.LIZIZ());
                        }
                        C07YY c07yyLIZIZ3 = C1623960sFj.LIZIZ("pk_ps_wait_with_time_out");
                        c07yyLIZIZ3.LIZJ(((AbstractC1625090sHY) c1623620sFB.LIZ).b, "winner_card");
                        c07yyLIZIZ3.LIZJ(c1625800sIh.LIZIZ.b, "losing_card");
                        c07yyLIZIZ3.LIZLLL();
                        InterfaceC1623900sFd interfaceC1623900sFdLIZ3 = C1623960sFj.LIZ();
                        if (interfaceC1623900sFdLIZ3 != null) {
                            interfaceC1623900sFdLIZ3.LIZIZ(new C07YS(c07yyLIZIZ3));
                        }
                        if (interfaceC1625470sIAScheduler != null) {
                            interfaceC1625470sIAScheduler.Pb1(new ALambdaS505S0200000_32(c1625800sIh, interfaceC1625570sIKLIZIZ, 15));
                        }
                        objectRef.element = ((AbstractC1625090sHY) c1623620sFB.LIZ).b.toString();
                    } else {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(this.LJ.name());
                        sb4.append("：fight result is unknown");
                        String strRelease4 = StringBuilderCache.release(sb4);
                        if (interfaceC1623900sFdMonitor2 != null) {
                            CardAlogParamsBuilder cardAlogParamsBuilder4 = new CardAlogParamsBuilder();
                            cardAlogParamsBuilder4.LIZJ(strRelease4);
                            Pair[] pairArr4 = {TuplesKt.to("ours card", c1625800sIh.LIZIZ.b), TuplesKt.to("others card", ((AbstractC1625090sHY) c1623620sFB.LIZ).b)};
                            int i4 = 0;
                            do {
                                Pair pair4 = pairArr4[i4];
                                if (pair4 != null && (second3 = pair4.getSecond()) != null) {
                                    cardAlogParamsBuilder4.LIZ(second3, (String) pair4.getFirst());
                                }
                                i4++;
                            } while (i4 < 2);
                            interfaceC1623900sFdMonitor2.LIZ(cardAlogParamsBuilder4.LIZIZ());
                        }
                        C07YY c07yyLIZIZ4 = C1623960sFj.LIZIZ("pk_ps_result_unknown");
                        c07yyLIZIZ4.LIZJ(c1625800sIh.LIZIZ.b, "fight_card");
                        c07yyLIZIZ4.LIZJ(((AbstractC1625090sHY) c1623620sFB.LIZ).b, "to_fight_card");
                        c07yyLIZIZ4.LIZJ = 1000L;
                        InterfaceC1623900sFd interfaceC1623900sFdLIZ4 = C1623960sFj.LIZ();
                        if (interfaceC1623900sFdLIZ4 != null) {
                            interfaceC1623900sFdLIZ4.LIZIZ(new C07YS(c07yyLIZIZ4));
                        }
                        objectRef.element = ((AbstractC1625090sHY) c1623620sFB.LIZ).b.toString();
                    }
                    if (interfaceC1623880sFbNi != null) {
                        interfaceC1623880sFbNi.LLJI(c1625800sIh.LIZIZ);
                    }
                    LJFF(new ALambdaS505S0200000_32(objectRef, (Ref.ObjectRef<String>) c1625800sIh, (C1625800sIh) 13));
                    return;
                }
            }
        }
        if (C1414400mnj.LIZ.getValue().booleanValue()) {
            C1625800sIh c1625800sIh2 = (C1625800sIh) c1625860sIn.LIZ;
            if (c1625800sIh2 != null && (interfaceC1625280sHr = c1625800sIh2.LIZ) != null && (interfaceC1623900sFdMonitor = interfaceC1625280sHr.monitor()) != null) {
                CardAlogParamsBuilder cardAlogParamsBuilder5 = new CardAlogParamsBuilder();
                cardAlogParamsBuilder5.LIZJ("PkPs continueProcess in opt");
                Pair[] pairArr5 = {TuplesKt.to("task", String.valueOf(this.LJI)), TuplesKt.to("skipProcessNext", Boolean.valueOf(this.LJII))};
                int i5 = 0;
                do {
                    Pair pair5 = pairArr5[i5];
                    if (pair5 != null && (second = pair5.getSecond()) != null) {
                        cardAlogParamsBuilder5.LIZ(second, (String) pair5.getFirst());
                    }
                    i5++;
                } while (i5 < 2);
                interfaceC1623900sFdMonitor.LIZ(cardAlogParamsBuilder5.LIZIZ());
            }
            if (this.LJI != null) {
                Observable<Long> observableTimer = Observable.timer(1000L, TimeUnit.MILLISECONDS);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                this.LJFF = observableTimer.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 48), 35));
                return;
            } else {
                if (!this.LJII) {
                    LJ();
                    return;
                }
                return;
            }
        }
        LJ();
    }
}
