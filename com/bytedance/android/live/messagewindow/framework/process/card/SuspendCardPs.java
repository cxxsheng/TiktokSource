package com.bytedance.android.live.messagewindow.framework.process.card;

import X.AbstractC1625090sHY;
import X.AbstractC1625690sIW;
import X.C1623620sFB;
import X.C1625800sIh;
import X.C1625860sIn;
import X.InterfaceC1623880sFb;
import X.InterfaceC1625470sIA;
import X.InterfaceC1625850sIm;
import kotlin.jvm.internal.ALambdaS557S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class SuspendCardPs extends AbstractC1625690sIW {
    public final long LJ;
    public final CardPsId LJFF = CardPsId.SuspendCard;

    @Override // X.AbstractC1625690sIW
    public final CardPsId LIZIZ() {
        return this.LJFF;
    }

    public SuspendCardPs(long j) {
        this.LJ = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1625690sIW
    public final void LIZLLL(InterfaceC1625850sIm<C1625800sIh> chain) {
        C1623620sFB c1623620sFBLLJILJILJ;
        Intrinsics.checkNotNullParameter(chain, "chain");
        C1625800sIh c1625800sIh = (C1625800sIh) ((C1625860sIn) chain).LIZ;
        InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB> interfaceC1623880sFbNi = c1625800sIh.LIZ.Ni(c1625800sIh.LIZIZ.getPosition());
        if (interfaceC1623880sFbNi != null) {
            c1623620sFBLLJILJILJ = interfaceC1623880sFbNi.LLJILJILJ(c1625800sIh.LIZIZ);
        } else {
            c1623620sFBLLJILJILJ = null;
        }
        InterfaceC1625470sIA interfaceC1625470sIAScheduler = c1625800sIh.LIZ.scheduler();
        if (c1623620sFBLLJILJILJ != null) {
            c1623620sFBLLJILJILJ.LIZIZ(this.LJ, new ALambdaS557S0200000_32(interfaceC1625470sIAScheduler, c1625800sIh, 4));
        }
        LJ();
    }
}
