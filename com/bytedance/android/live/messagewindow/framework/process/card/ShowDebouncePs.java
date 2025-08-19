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
import X.InterfaceC1625850sIm;
import com.bytedance.android.live.room.api.messagewindow.monitor.CardAlogParamsBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ShowDebouncePs extends AbstractC1625690sIW {
    public final CardPsId LJ = CardPsId.ShowDebounce;

    @Override // X.AbstractC1625690sIW
    public final CardPsId LIZIZ() {
        return this.LJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1625690sIW
    public final void LIZLLL(InterfaceC1625850sIm<C1625800sIh> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        C1625800sIh c1625800sIh = (C1625800sIh) ((C1625860sIn) chain).LIZ;
        InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB> interfaceC1623880sFbNi = c1625800sIh.LIZ.Ni(c1625800sIh.LIZIZ.getPosition());
        if (interfaceC1623880sFbNi != null) {
            if (interfaceC1623880sFbNi.LLIZ(c1625800sIh.LIZIZ)) {
                InterfaceC1623900sFd interfaceC1623900sFdMonitor = c1625800sIh.LIZ.monitor();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LJ.name());
                sb.append(" process fail, the card is showing now");
                String strRelease = StringBuilderCache.release(sb);
                if (interfaceC1623900sFdMonitor != null) {
                    CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
                    cardAlogParamsBuilder.LIZJ(strRelease);
                    interfaceC1623900sFdMonitor.LIZ(cardAlogParamsBuilder.LIZIZ());
                }
                C07YY c07yyLIZIZ = C1623960sFj.LIZIZ("show_debounce_ps_intercept");
                InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
                if (interfaceC1623900sFdLIZ != null) {
                    interfaceC1623900sFdLIZ.LIZIZ(new C07YS(c07yyLIZIZ));
                }
                LJFF(AFLambdaS390S0000000_32.get$arr$(26));
                return;
            }
            interfaceC1623880sFbNi.LLILZ(c1625800sIh.LIZIZ);
        }
        LJ();
    }
}
