package com.bytedance.android.live.messagewindow.framework.manager;

import X.AbstractC1625090sHY;
import X.C1623620sFB;
import X.C1627510sLS;
import X.InterfaceC1623880sFb;
import X.InterfaceC1623990sFm;
import X.InterfaceC1625070sHW;
import X.InterfaceC1625280sHr;
import X.InterfaceC1625290sHs;
import X.InterfaceC1625470sIA;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public abstract class AbsWindowManager extends C1627510sLS implements InterfaceC1623990sFm {
    public abstract InterfaceC1625280sHr Zk1();

    public boolean al1(AbstractC1625090sHY msgWindow) {
        Intrinsics.checkNotNullParameter(msgWindow, "msgWindow");
        InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB> interfaceC1623880sFbNi = Zk1().Ni(msgWindow.getPosition());
        Intrinsics.checkNotNull(interfaceC1623880sFbNi, "null cannot be cast to non-null type com.bytedance.android.live.room.api.messagewindow.list.IMsgWindowRecordManager<com.bytedance.android.live.room.api.messagewindow.carrier.IMsgWindow, com.bytedance.android.live.room.api.messagewindow.list.MsgWindowRecord<com.bytedance.android.live.room.api.messagewindow.carrier.IMsgWindow>>");
        if (!interfaceC1623880sFbNi.LLJILLL(msgWindow)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1623990sFm
    public final void VN(AbstractC1625090sHY msgWindow) {
        InterfaceC1625470sIA interfaceC1625470sIAScheduler;
        Intrinsics.checkNotNullParameter(msgWindow, "msgWindow");
        InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB> interfaceC1623880sFbNi = Zk1().Ni(msgWindow.getPosition());
        Intrinsics.checkNotNull(interfaceC1623880sFbNi, "null cannot be cast to non-null type com.bytedance.android.live.room.api.messagewindow.list.IMsgWindowRecordManager<com.bytedance.android.live.room.api.messagewindow.carrier.IMsgWindow, com.bytedance.android.live.room.api.messagewindow.list.MsgWindowRecord<com.bytedance.android.live.room.api.messagewindow.carrier.IMsgWindow>>");
        if ((interfaceC1623880sFbNi.LLIZ(msgWindow) || msgWindow.isShowing()) && (interfaceC1625470sIAScheduler = Zk1().scheduler()) != null) {
            interfaceC1625470sIAScheduler.Pb1(new ALambdaS916S0100000_32((InterfaceC1625070sHW) msgWindow, 41));
        }
    }

    public boolean bl1(InterfaceC1625070sHW msgWindow) {
        InterfaceC1625290sHs<AbstractC1625090sHY> interfaceC1625290sHsP81;
        Intrinsics.checkNotNullParameter(msgWindow, "msgWindow");
        InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB> interfaceC1623880sFbNi = Zk1().Ni(msgWindow.getPosition());
        Intrinsics.checkNotNull(interfaceC1623880sFbNi, "null cannot be cast to non-null type com.bytedance.android.live.room.api.messagewindow.list.IMsgWindowRecordManager<com.bytedance.android.live.room.api.messagewindow.carrier.IMsgWindow, com.bytedance.android.live.room.api.messagewindow.list.MsgWindowRecord<com.bytedance.android.live.room.api.messagewindow.carrier.IMsgWindow>>");
        if (interfaceC1623880sFbNi.LLIZ(msgWindow)) {
            if (!msgWindow.isShowing() && (interfaceC1625290sHsP81 = Zk1().p81(msgWindow.getPosition())) != null) {
                interfaceC1625290sHsP81.j6(msgWindow, true, AFLambdaS330S0000000_32.get$arr$(10));
            }
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1623990sFm
    public final void kg1(InterfaceC1625070sHW msgWindow) {
        InterfaceC1625470sIA interfaceC1625470sIAScheduler;
        Intrinsics.checkNotNullParameter(msgWindow, "msgWindow");
        if (!bl1(msgWindow) && (interfaceC1625470sIAScheduler = Zk1().scheduler()) != null) {
            interfaceC1625470sIAScheduler.Pb1(new ALambdaS916S0100000_32(msgWindow, 42));
        }
    }

    @Override // X.InterfaceC1623990sFm
    public final void uJ0(AbstractC1625090sHY msgWindow) {
        InterfaceC1625470sIA interfaceC1625470sIAScheduler;
        Intrinsics.checkNotNullParameter(msgWindow, "msgWindow");
        if (!al1(msgWindow) && (interfaceC1625470sIAScheduler = Zk1().scheduler()) != null) {
            interfaceC1625470sIAScheduler.Pb1(new ALambdaS916S0100000_32((InterfaceC1625070sHW) msgWindow, 40));
        }
    }
}
