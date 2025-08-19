package com.bytedance.android.live.messagewindow.framework.process.card;

import X.AbstractC1625090sHY;
import X.AbstractC1625690sIW;
import X.C07YC;
import X.C07YS;
import X.C07YY;
import X.C1623620sFB;
import X.C1623960sFj;
import X.C1625440sI7;
import X.C1625750sIc;
import X.C1625800sIh;
import X.C1625860sIn;
import X.InterfaceC1623880sFb;
import X.InterfaceC1623900sFd;
import X.InterfaceC1625290sHs;
import X.InterfaceC1625850sIm;
import com.bytedance.android.live.room.api.messagewindow.monitor.CardAlogParamsBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS306S0300000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class AttachContainerPs extends AbstractC1625690sIW {
    public final CardPsId LJ = CardPsId.AttachContainer;

    @Override // X.AbstractC1625690sIW
    public final CardPsId LIZIZ() {
        return this.LJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1625690sIW
    public final void LIZLLL(InterfaceC1625850sIm<C1625800sIh> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        C1625800sIh c1625800sIh = (C1625800sIh) ((C1625860sIn) chain).LIZ;
        AbstractC1625090sHY abstractC1625090sHY = c1625800sIh.LIZIZ;
        InterfaceC1625290sHs<AbstractC1625090sHY> interfaceC1625290sHsP81 = c1625800sIh.LIZ.p81(abstractC1625090sHY.getPosition());
        InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB> interfaceC1623880sFbNi = c1625800sIh.LIZ.Ni(abstractC1625090sHY.getPosition());
        if (interfaceC1625290sHsP81 != null) {
            interfaceC1625290sHsP81.I8(abstractC1625090sHY, new ALambdaS306S0300000_32((InterfaceC1623880sFb) interfaceC1623880sFbNi, (InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB>) abstractC1625090sHY, (AbstractC1625090sHY) this, (AttachContainerPs) 4));
            return;
        }
        InterfaceC1623900sFd interfaceC1623900sFdMonitor = c1625800sIh.LIZ.monitor();
        if (interfaceC1623900sFdMonitor != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LJ.name());
            sb.append(" process fail");
            cardAlogParamsBuilder.LIZJ(StringBuilderCache.release(sb));
            cardAlogParamsBuilder.LIZ = new IllegalStateException("the IMsgWindowContainer is null");
            interfaceC1623900sFdMonitor.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
        final String strLJI = C07YC.LJI(null);
        final String strLJFF = C07YC.LJFF(c1625800sIh.LIZ.getRoomContext(), c1625800sIh.LIZ.getDataCenter());
        C07YY c07yyLIZIZ = C1623960sFj.LIZIZ("attach_container_ps_fail_by_null_container");
        c07yyLIZIZ.LIZJ = 1000L;
        c07yyLIZIZ.LIZIZ(strLJI);
        c07yyLIZIZ.LIZJ(strLJFF, "container_load_msg");
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            interfaceC1623900sFdLIZ.LIZIZ(new C07YS(c07yyLIZIZ));
        }
        LJFF(new Function1<C1625750sIc, Unit>() { // from class: com.bytedance.android.live.messagewindow.framework.process.card.AttachContainerPs$onProcess$2$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C1625750sIc c1625750sIc) {
                C1625750sIc toFail = c1625750sIc;
                Intrinsics.checkNotNullParameter(toFail, "$this$toFail");
                toFail.LIZ(TuplesKt.to("stack_msg", strLJI), TuplesKt.to("load_msg", strLJFF));
                C1625440sI7 c1625440sI7 = new C1625440sI7();
                c1625440sI7.LIZIZ = "the card container(MsgWindowCardTetris) is unready in AttachContainerPs";
                toFail.LIZJ = c1625440sI7;
                return Unit.INSTANCE;
            }
        });
    }
}
