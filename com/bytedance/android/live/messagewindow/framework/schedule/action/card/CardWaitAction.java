package com.bytedance.android.live.messagewindow.framework.schedule.action.card;

import X.AbstractC1625690sIW;
import X.C07YS;
import X.C07YY;
import X.C0PBC;
import X.C1623960sFj;
import X.C1625510sIE;
import X.C1625700sIX;
import X.C1625800sIh;
import X.C1625870sIo;
import X.C1625910sIs;
import X.InterfaceC1623900sFd;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.messagewindow.framework.process.card.CardPsId;
import com.bytedance.android.live.messagewindow.framework.process.card.HideCardPs;
import com.bytedance.android.live.messagewindow.framework.process.card.SuspendCardPs;
import com.bytedance.android.live.messagewindow.framework.process.card.TransitionAnimPs;
import com.bytedance.android.live.room.api.messagewindow.monitor.CardAlogParamsBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class CardWaitAction extends CardAction {
    public CallbackRunnable _d_p;
    public final C1625800sIh e;
    public final long f;

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("—————— 卡片 ");
            sb.append(this.e.LIZIZ.b);
            sb.append(" 处理挂起流程 ——————");
            cardAlogParamsBuilder.LIZJ(StringBuilderCache.release(sb));
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
        C1625800sIh c1625800sIh = this.e;
        c1625800sIh.getClass();
        c1625800sIh.LIZJ = this;
        List<AbstractC1625690sIW> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1625690sIW[]{new AbstractC1625690sIW() { // from class: X.0sID
            public final CardPsId LJ = CardPsId.SuspendDebounce;

            @Override // X.AbstractC1625690sIW
            public final CardPsId LIZIZ() {
                return this.LJ;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC1625690sIW
            public final void LIZLLL(InterfaceC1625850sIm<C1625800sIh> chain) {
                Intrinsics.checkNotNullParameter(chain, "chain");
                C1625800sIh c1625800sIh2 = (C1625800sIh) ((C1625860sIn) chain).LIZ;
                InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB> interfaceC1623880sFbNi = c1625800sIh2.LIZ.Ni(c1625800sIh2.LIZIZ.getPosition());
                if (interfaceC1623880sFbNi != null && interfaceC1623880sFbNi.LLIZLLLIL(c1625800sIh2.LIZIZ)) {
                    InterfaceC1623900sFd interfaceC1623900sFdMonitor = c1625800sIh2.LIZ.monitor();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.LJ.name());
                    sb2.append(" process fail, the card is already in waiting list");
                    String strRelease = StringBuilderCache.release(sb2);
                    if (interfaceC1623900sFdMonitor != null) {
                        CardAlogParamsBuilder cardAlogParamsBuilder2 = new CardAlogParamsBuilder();
                        cardAlogParamsBuilder2.LIZJ(strRelease);
                        interfaceC1623900sFdMonitor.LIZ(cardAlogParamsBuilder2.LIZIZ());
                    }
                    C07YY c07yyLIZIZ = C1623960sFj.LIZIZ("suspend_debounce_ps_intercept");
                    InterfaceC1623900sFd interfaceC1623900sFdLIZ2 = C1623960sFj.LIZ();
                    if (interfaceC1623900sFdLIZ2 != null) {
                        interfaceC1623900sFdLIZ2.LIZIZ(new C07YS(c07yyLIZIZ));
                    }
                    LJFF(null);
                    return;
                }
                LJ();
            }
        }, new TransitionAnimPs(false), new HideCardPs(), new SuspendCardPs(this.f), new C1625510sIE(), new C1625700sIX()});
        for (AbstractC1625690sIW abstractC1625690sIW : listListOf) {
            RxUtilKt.LIZIZ(C0PBC.LIZJ(abstractC1625690sIW.LIZJ).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, abstractC1625690sIW, 19), 40)), this.d);
        }
        C07YY c07yyLIZIZ = C1623960sFj.LIZIZ("card_wait_action_start");
        c07yyLIZIZ.LIZ(this.e.LIZIZ.b);
        InterfaceC1623900sFd interfaceC1623900sFdLIZ2 = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ2 != null) {
            interfaceC1623900sFdLIZ2.LIZIZ(new C07YS(c07yyLIZIZ));
        }
        new C1625870sIo(this.e, listListOf).LIZ(this.e);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardWaitAction(C1625800sIh session, long j) {
        super(C1625910sIs.LIZIZ);
        Intrinsics.checkNotNullParameter(session, "session");
        this.e = session;
        this.f = j;
    }
}
