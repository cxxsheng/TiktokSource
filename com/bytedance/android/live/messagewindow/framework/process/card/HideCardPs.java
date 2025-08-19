package com.bytedance.android.live.messagewindow.framework.process.card;

import X.AbstractC1625090sHY;
import X.AbstractC1625690sIW;
import X.C07YS;
import X.C07YY;
import X.C1623620sFB;
import X.C1623960sFj;
import X.C1625800sIh;
import X.C1625860sIn;
import X.InterfaceC1623880sFb;
import X.InterfaceC1623900sFd;
import X.InterfaceC1625290sHs;
import X.InterfaceC1625850sIm;
import com.bytedance.android.live.room.api.messagewindow.monitor.CardAlogParamsBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.ALambdaS306S0300000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class HideCardPs extends AbstractC1625690sIW {
    public final CardPsId LJ = CardPsId.HideCard;

    @Override // X.AbstractC1625690sIW
    public final CardPsId LIZIZ() {
        return this.LJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1625690sIW
    public final void LIZLLL(InterfaceC1625850sIm<C1625800sIh> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        C1625800sIh c1625800sIh = (C1625800sIh) ((C1625860sIn) chain).LIZ;
        InterfaceC1625290sHs<AbstractC1625090sHY> interfaceC1625290sHsP81 = c1625800sIh.LIZ.p81(c1625800sIh.LIZIZ.getPosition());
        InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB> interfaceC1623880sFbNi = c1625800sIh.LIZ.Ni(c1625800sIh.LIZIZ.getPosition());
        if (interfaceC1625290sHsP81 != null) {
            interfaceC1625290sHsP81.j6(c1625800sIh.LIZIZ, false, new ALambdaS306S0300000_32((InterfaceC1623880sFb) interfaceC1623880sFbNi, (InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB>) c1625800sIh, (C1625800sIh) this, (HideCardPs) 5));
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
        C07YY c07yyLIZIZ = C1623960sFj.LIZIZ("hide_card_ps_fail_by_null_container");
        c07yyLIZIZ.LIZJ = 1000L;
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            interfaceC1623900sFdLIZ.LIZIZ(new C07YS(c07yyLIZIZ));
        }
        LJFF(new ALambdaS916S0100000_32(c1625800sIh, 46));
    }
}
