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
import X.InterfaceC1625470sIA;
import X.InterfaceC1625850sIm;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class NotifyCardShowPs extends AbstractC1625690sIW {
    public final CardPsId LJ = CardPsId.NotifyCardShow;

    @Override // X.AbstractC1625690sIW
    public final CardPsId LIZIZ() {
        return this.LJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1625690sIW
    public final void LIZLLL(InterfaceC1625850sIm<C1625800sIh> chain) {
        C1623620sFB c1623620sFBLLJIJIL;
        Intrinsics.checkNotNullParameter(chain, "chain");
        C1625800sIh c1625800sIh = (C1625800sIh) ((C1625860sIn) chain).LIZ;
        InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB> interfaceC1623880sFbNi = c1625800sIh.LIZ.Ni(c1625800sIh.LIZIZ.getPosition());
        InterfaceC1625470sIA interfaceC1625470sIAScheduler = c1625800sIh.LIZ.scheduler();
        LJ();
        if (interfaceC1623880sFbNi != null && (c1623620sFBLLJIJIL = interfaceC1623880sFbNi.LLJIJIL()) != null) {
            C07YY c07yyLIZIZ = C1623960sFj.LIZIZ("notify_card_show_process");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("通知 ");
            sb.append(((AbstractC1625090sHY) c1623620sFBLLJIJIL.LIZ).b);
            sb.append(" 展示 by ");
            sb.append(c1625800sIh.LIZIZ.b);
            String info = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(info, "info");
            c07yyLIZIZ.LIZLLL = info;
            InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
            if (interfaceC1623900sFdLIZ != null) {
                interfaceC1623900sFdLIZ.LIZIZ(new C07YS(c07yyLIZIZ));
            }
            c1623620sFBLLJIJIL.LIZ();
            if (interfaceC1625470sIAScheduler != null) {
                interfaceC1625470sIAScheduler.Pb1(new ALambdaS916S0100000_32(c1623620sFBLLJIJIL, 47));
            }
        }
    }
}
