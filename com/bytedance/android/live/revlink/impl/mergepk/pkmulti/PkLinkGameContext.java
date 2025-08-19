package com.bytedance.android.live.revlink.impl.mergepk.pkmulti;

import X.C0AHR;
import X.C1486680ogJ;
import X.C15979067i;
import X.C1627510sLS;
import X.C17G4;
import X.C20875216fj;
import X.C20903816kL;
import X.C20910016lL;
import X.C2482709hO;
import X.C2482809hP;
import X.InterfaceC1487320ohL;
import X.InterfaceC15980067j;
import X.InterfaceC1638720sdX;
import X.InterfaceC1641590siA;
import X.InterfaceC20875316fk;
import X.InterfaceC20897816jN;
import X.InterfaceC20901816k1;
import Y.AActionS602S0100000_43;
import Y.AConsumerS130S0100000_43;
import com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.IProfitGameStatusMessageBridget;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class PkLinkGameContext extends C1627510sLS implements InterfaceC20875316fk {
    public final InterfaceC20901816k1 b;
    public final CompositeDisposable c;
    public final IRoom d;
    public int e;
    public boolean f;
    public long g;
    public Map<String, String> h;

    @Override // X.InterfaceC20875316fk
    public final Map<String, String> GV() {
        return this.h;
    }

    @Override // X.InterfaceC20875316fk
    public final int fW() {
        return this.e;
    }

    @Override // X.InterfaceC20875316fk
    public final long getWatchDuration() {
        return (System.currentTimeMillis() - this.g) / 1000;
    }

    public final void Zk1(InterfaceC1638720sdX interfaceC1638720sdX) {
        InterfaceC20901816k1 interfaceC20901816k1;
        C20875216fj c20875216fjF0;
        C20903816kL c20903816kLN;
        C20875216fj c20875216fjF02;
        if (interfaceC1638720sdX == null) {
            return;
        }
        if (interfaceC1638720sdX instanceof IProfitGameStatusMessageBridget) {
            IProfitGameStatusMessage iProfitGameStatusMessage = (IProfitGameStatusMessage) ((FlexModel) interfaceC1638720sdX).castTo(IProfitGameStatusMessage.class);
            int gameStatus = iProfitGameStatusMessage.getGameStatus();
            IProfitGameStatusMessage.GameStatus gameStatus2 = IProfitGameStatusMessage.GameStatus.BizStart;
            long jLIZJ = 0;
            if (gameStatus == gameStatus2.ordinal()) {
                if (this.f) {
                    return;
                }
                iProfitGameStatusMessage.getGameExtra();
                this.f = true;
                this.h = MapsKt__MapsKt.toMutableMap(iProfitGameStatusMessage.getTrackInfo());
                this.g = System.currentTimeMillis();
                this.e = gameStatus2.ordinal();
                InterfaceC20901816k1 interfaceC20901816k12 = this.b;
                if (interfaceC20901816k12 != null && (c20875216fjF02 = interfaceC20901816k12.F0()) != null) {
                    c20875216fjF02.LIZ(0L, "", "game_link");
                    return;
                }
                return;
            }
            this.f = false;
            if (this.e == gameStatus2.ordinal() && (interfaceC20901816k1 = this.b) != null && (c20875216fjF0 = interfaceC20901816k1.F0()) != null) {
                InterfaceC20901816k1 interfaceC20901816k13 = this.b;
                if (interfaceC20901816k13 != null && (c20903816kLN = interfaceC20901816k13.N()) != null) {
                    jLIZJ = c20903816kLN.LIZJ();
                }
                c20875216fjF0.LIZIZ(7, "game_link", 0L, "", jLIZJ);
            }
            this.e = IProfitGameStatusMessage.GameStatus.BizEnd.ordinal();
            return;
        }
        if (interfaceC1638720sdX instanceof ILinkMicBattleMessageBridge) {
            this.h.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PkLinkGameContext(InterfaceC20901816k1 interfaceC20901816k1, InterfaceC1641590siA interfaceC1641590siA, InterfaceC20897816jN interfaceC20897816jN, InterfaceC1487320ohL interfaceC1487320ohL) throws Throwable {
        IRoomBase iRoomBaseSF0;
        C17G4 roomContext;
        Pair<Integer, Map<String, String>> pairV80;
        C17G4 roomContext2;
        this.b = interfaceC20901816k1;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.c = compositeDisposable;
        if (interfaceC1487320ohL != null && (roomContext2 = interfaceC1487320ohL.getRoomContext()) != null) {
            iRoomBaseSF0 = roomContext2.sF0();
        } else {
            iRoomBaseSF0 = null;
        }
        IRoom iRoom = iRoomBaseSF0 instanceof IRoom ? (IRoom) iRoomBaseSF0 : null;
        this.d = iRoom;
        new C20910016lL(interfaceC20901816k1, false, iRoom, interfaceC20897816jN);
        this.e = IProfitGameStatusMessage.GameStatus.Default.ordinal();
        this.h = new LinkedHashMap();
        if (interfaceC1641590siA != null) {
            C2482709hO c2482709hO = C2482709hO.LJFF;
            Lazy lazy = C2482809hP.LIZ;
            Intrinsics.checkNotNullParameter(c2482709hO, "<this>");
            DisposableKt.bind(interfaceC1641590siA.i91((C0AHR) C2482809hP.LJJIII.getValue(), false, null).subscribe(new AConsumerS130S0100000_43((Function1) new PkLinkGameContext$1$1(this), 757)), compositeDisposable);
            DisposableKt.bind(interfaceC1641590siA.i91(C2482809hP.LIZJ(c2482709hO), false, null).subscribe(new AConsumerS130S0100000_43((Function1) new PkLinkGameContext$1$2(this), 758)), compositeDisposable);
        }
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1487320ohL interfaceC1487320ohL2 = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        if (interfaceC1487320ohL2 != null && (roomContext = interfaceC1487320ohL2.getRoomContext()) != null && (pairV80 = roomContext.V80()) != null) {
            this.e = pairV80.getFirst().intValue();
            for (Object obj : pairV80.getSecond().keySet()) {
                Map<String, String> map = this.h;
                String str = pairV80.getSecond().get(obj);
                if (str == null) {
                    str = "";
                }
                map.put(obj, str);
            }
            this.f = true;
        }
        Yk1().subscribe(new AActionS602S0100000_43(this, 43));
    }
}
