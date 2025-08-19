package com.bytedance.android.live.messagewindow.framework.process.card;

import X.AbstractC1625090sHY;
import X.AbstractC1625410sI4;
import X.AbstractC1625690sIW;
import X.C07YS;
import X.C07YY;
import X.C1623620sFB;
import X.C1623960sFj;
import X.C1625430sI6;
import X.C1625800sIh;
import X.InterfaceC1623880sFb;
import X.InterfaceC1623900sFd;
import X.InterfaceC1625680sIV;
import X.InterfaceC1625850sIm;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.room.api.messagewindow.monitor.CardAlogParamsBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS114S1200000_32;
import kotlin.jvm.internal.ALambdaS29S0600000_32;
import kotlin.jvm.internal.ALambdaS38S0500000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class InterceptShowPs extends AbstractC1625690sIW {
    public Disposable LJFF;
    public int LJII;
    public final CardPsId LJ = CardPsId.InterceptShow;
    public int LJI = Integer.MIN_VALUE;

    @Override // X.AbstractC1625690sIW
    public final CardPsId LIZIZ() {
        return this.LJ;
    }

    @Override // X.AbstractC1625690sIW
    public final void LIZLLL(InterfaceC1625850sIm<C1625800sIh> chain) {
        Collection<InterfaceC1625680sIV> collectionLJIJJ;
        Disposable disposable;
        Object next;
        Object second;
        Single<Boolean> singleObserveOn;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Disposable disposable2 = this.LJFF;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        C1625800sIh c1625800sIhLJJLIIIJILLIZJL = chain.LJJLIIIJILLIZJL();
        InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB> interfaceC1623880sFbNi = c1625800sIhLJJLIIIJILLIZJL.LIZ.Ni(c1625800sIhLJJLIIIJILLIZJL.LIZIZ.getPosition());
        AbstractC1625090sHY abstractC1625090sHY = c1625800sIhLJJLIIIJILLIZJL.LIZIZ;
        if (abstractC1625090sHY != null && (collectionLJIJJ = abstractC1625090sHY.LJIJJ()) != null) {
            if (this.LJI == Integer.MIN_VALUE) {
                this.LJI = collectionLJIJJ.size() + 3;
            }
            Iterator<T> it = collectionLJIJJ.iterator();
            while (true) {
                disposable = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (((InterfaceC1625680sIV) next).LIZIZ(c1625800sIhLJJLIIIJILLIZJL.LIZIZ)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            InterfaceC1625680sIV interfaceC1625680sIV = (InterfaceC1625680sIV) next;
            if (interfaceC1625680sIV != null) {
                interfaceC1625680sIV.onIntercept();
                InterfaceC1623900sFd interfaceC1623900sFdMonitor = c1625800sIhLJJLIIIJILLIZJL.LIZ.monitor();
                Single<Boolean> singleLIZ = interfaceC1625680sIV.LIZ();
                if (singleLIZ != null && (singleObserveOn = singleLIZ.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = singleObserveOn.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS29S0600000_32(this, (InterceptShowPs) chain, (InterfaceC1625850sIm<C1625800sIh>) interfaceC1623900sFdMonitor, (InterfaceC1623900sFd) interfaceC1623880sFbNi, (InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB>) c1625800sIhLJJLIIIJILLIZJL, (C1625800sIh) interfaceC1625680sIV, (InterfaceC1625680sIV) 1), 34), new AConsumerS119S0100000_32((Function1) new ALambdaS38S0500000_32(this, (InterceptShowPs) interfaceC1623900sFdMonitor, (InterfaceC1623900sFd) interfaceC1623880sFbNi, (InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB>) c1625800sIhLJJLIIIJILLIZJL, (C1625800sIh) interfaceC1625680sIV, (InterfaceC1625680sIV) 0), 34))) != null) {
                    disposable = disposableSubscribe;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.LJ.name());
                    sb.append(" intercept show");
                    String strRelease = StringBuilderCache.release(sb);
                    if (interfaceC1623900sFdMonitor != null) {
                        CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
                        cardAlogParamsBuilder.LIZJ(strRelease);
                        int i = 0;
                        Pair[] pairArr = {TuplesKt.to("showStrategy", this), TuplesKt.to("cardId", c1625800sIhLJJLIIIJILLIZJL.LIZIZ.b)};
                        do {
                            Pair pair = pairArr[i];
                            if (pair != null && (second = pair.getSecond()) != null) {
                                cardAlogParamsBuilder.LIZ(second, (String) pair.getFirst());
                            }
                            i++;
                        } while (i < 2);
                        interfaceC1623900sFdMonitor.LIZ(cardAlogParamsBuilder.LIZIZ());
                    }
                    C07YY c07yyLIZIZ = C1623960sFj.LIZIZ("intercept_show_ps_intercept");
                    c07yyLIZIZ.LIZLLL();
                    InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
                    if (interfaceC1623900sFdLIZ != null) {
                        interfaceC1623900sFdLIZ.LIZIZ(new C07YS(c07yyLIZIZ));
                    }
                    Disposable disposable3 = this.LJFF;
                    if (disposable3 != null) {
                        disposable3.dispose();
                    }
                    if (interfaceC1623880sFbNi != null) {
                        interfaceC1623880sFbNi.LLJI(c1625800sIhLJJLIIIJILLIZJL.LIZIZ);
                    }
                    LJFF(new ALambdaS114S1200000_32(interfaceC1625680sIV, this, strRelease, 3));
                }
                this.LJFF = disposable;
                return;
            }
        }
        LJ();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0sI4, X.0sI6] */
    public static C1625430sI6 LJI(InterfaceC1625680sIV interfaceC1625680sIV, String str) {
        String string;
        Object identity = interfaceC1625680sIV.getIdentity();
        if (identity == null || (string = identity.toString()) == null) {
            string = "";
        }
        ?? r1 = new AbstractC1625410sI4(string) { // from class: X.0sI6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
                Intrinsics.checkNotNullParameter(string, "id");
            }
        };
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        r1.LIZIZ = str;
        return r1;
    }
}
