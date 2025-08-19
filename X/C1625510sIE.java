package X;

import com.bytedance.android.live.messagewindow.framework.process.card.CardPsId;
import com.bytedance.android.live.room.api.messagewindow.monitor.CardAlogParamsBuilder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sIE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1625510sIE extends AbstractC1625690sIW {
    public final CardPsId LJ = CardPsId.LogCardRecordsPs;

    @Override // X.AbstractC1625690sIW
    public final CardPsId LIZIZ() {
        return this.LJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1625690sIW
    public final void LIZLLL(InterfaceC1625850sIm<C1625800sIh> chain) {
        String strLLILZLL;
        Intrinsics.checkNotNullParameter(chain, "chain");
        C1625800sIh c1625800sIh = (C1625800sIh) ((C1625860sIn) chain).LIZ;
        InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB> interfaceC1623880sFbNi = c1625800sIh.LIZ.Ni(c1625800sIh.LIZIZ.getPosition());
        if (interfaceC1623880sFbNi != null) {
            strLLILZLL = interfaceC1623880sFbNi.LLILZLL();
        } else {
            strLLILZLL = null;
        }
        InterfaceC1623900sFd interfaceC1623900sFdMonitor = c1625800sIh.LIZ.monitor();
        if (interfaceC1623900sFdMonitor != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZJ(String.valueOf(this.LJ.name()));
            cardAlogParamsBuilder.LIZJ(strLLILZLL);
            interfaceC1623900sFdMonitor.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
        C07YY c07yyLIZIZ = C1623960sFj.LIZIZ("log_card_records_ps_process");
        c07yyLIZIZ.LIZJ(strLLILZLL, "card_record_info");
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            interfaceC1623900sFdLIZ.LIZIZ(new C07YS(c07yyLIZIZ));
        }
        LJ();
    }
}
