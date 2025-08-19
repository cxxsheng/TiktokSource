package com.bytedance.android.live.revlink.link.infra.lifecontrol;

import X.C0AHR;
import X.C2482709hO;
import X.C2482809hP;
import X.InterfaceC1487320ohL;
import X.InterfaceC1628390sMs;
import X.InterfaceC1638720sdX;
import X.InterfaceC1641590siA;
import Y.AConsumerS130S0100000_43;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleFinishMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class PKLongBizHandler {
    public final boolean LIZ;
    public final InterfaceC1641590siA LIZIZ;
    public final InterfaceC1628390sMs LIZJ;
    public final InterfaceC1487320ohL LIZLLL;
    public final CompositeDisposable LJ;

    public final void LIZ() {
        InterfaceC1641590siA interfaceC1641590siA = this.LIZIZ;
        C2482709hO c2482709hO = C2482709hO.LJFF;
        Lazy lazy = C2482809hP.LIZ;
        Intrinsics.checkNotNullParameter(c2482709hO, "<this>");
        DisposableKt.bind(interfaceC1641590siA.i91((C0AHR) C2482809hP.LJII.getValue(), false, null).subscribe(new AConsumerS130S0100000_43((Function1) new PKLongBizHandler$attach$1(this), 351)), this.LJ);
    }

    public final void LIZIZ(ILinkMicBattleFinishMessage iLinkMicBattleFinishMessage) {
        IRoom iRoom;
        String cutShortPrompt = iLinkMicBattleFinishMessage.getCutShortPrompt();
        if (cutShortPrompt != null && cutShortPrompt.length() != 0) {
            IRoomBase iRoomBaseSF0 = this.LIZLLL.getRoomContext().sF0();
            String idStr = null;
            if ((iRoomBaseSF0 instanceof IRoom) && (iRoom = (IRoom) iRoomBaseSF0) != null) {
                idStr = iRoom.getIdStr();
            }
            InterfaceC1628390sMs interfaceC1628390sMs = this.LIZJ;
            if (interfaceC1628390sMs != null) {
                if (idStr == null) {
                    idStr = "";
                }
                InterfaceC1638720sdX interfaceC1638720sdXPs = interfaceC1628390sMs.ps(idStr, iLinkMicBattleFinishMessage.getCutShortPrompt());
                if (interfaceC1638720sdXPs != null) {
                    this.LIZIZ.n6(interfaceC1638720sdXPs, true);
                }
            }
        }
    }

    public PKLongBizHandler(boolean z, InterfaceC1641590siA messageService, InterfaceC1628390sMs interfaceC1628390sMs, InterfaceC1487320ohL roomService) {
        Intrinsics.checkNotNullParameter(messageService, "messageService");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        this.LIZ = z;
        this.LIZIZ = messageService;
        this.LIZJ = interfaceC1628390sMs;
        this.LIZLLL = roomService;
        this.LJ = new CompositeDisposable();
    }
}
