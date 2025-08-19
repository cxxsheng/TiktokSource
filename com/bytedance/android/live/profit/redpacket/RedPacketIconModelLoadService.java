package com.bytedance.android.live.profit.redpacket;

import X.C07VH;
import X.C1486680ogJ;
import X.C15979067i;
import X.C17O1;
import X.C17QR;
import X.C17SL;
import X.C17SM;
import X.C17SQ;
import X.C21095817aD;
import X.C658270Pl8;
import X.InterfaceC15980067j;
import X.InterfaceC1628150sMU;
import X.InterfaceC1628390sMs;
import X.InterfaceC1641580si9;
import X.InterfaceC1642330sjM;
import X.InterfaceC21093617Zr;
import Y.AConsumerS130S0100000_43;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData;
import com.bytedance.android.live.revenue.platform.container.api.CenterServiceType;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS1027S0100000_43;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes39.dex */
public final class RedPacketIconModelLoadService implements C07VH {
    public final RedPacketScope a;
    public final RedPacketViewModel b;
    public final C17QR c;
    public final InterfaceC1628150sMU d;
    public final InterfaceC1642330sjM e;
    public final RedPacketHybridService f;
    public final RedPacketRepository g;
    public final InterfaceC21093617Zr h;
    public final LuckyBoxClientService i;
    public final InterfaceC1641580si9 j;
    public final CompositeDisposable k;

    @Override // X.C07VH
    public final void onStop() {
        this.k.dispose();
    }

    public final void LIZ() {
        RxUtilKt.LIZIZ(RedPacketApiDataSource.LIZIZ(this.e.k6().getId()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 216), 130)), this.k);
    }

    @Override // X.C07VH
    public final void onStart() {
        if (this.a.getRedPacketContext().LIZ) {
            this.d.OF0(RedpacketClientIconModel.class, new ALambdaS874S0100000_43(this, 41));
            if (this.a.getRedPacketContext().LIZJ) {
                InterfaceC15980067j.LJJLIL.getClass();
                InterfaceC1628390sMs interfaceC1628390sMs = (InterfaceC1628390sMs) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1628390sMs.class);
                if (interfaceC1628390sMs != null) {
                    interfaceC1628390sMs.wi("WebcastLuckyBoxMessage");
                }
                RxUtilKt.LIZIZ(new RedPacketIMDataSource(this.j, this.k).e.take(1L).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 217), 130)), this.k);
                ((C17O1) C658270Pl8.LIZ(C17O1.class)).Rq(this.e.k6().getRoomId(), ILuckyBoxResponseData.class, new ALambdaS874S0100000_43(this, 43), null, null, new ALambdaS1027S0100000_43(this, 6), this.k);
                return;
            }
            return;
        }
        this.d.OF0(RedPacketIconModel.class, new ALambdaS874S0100000_43(this, 42));
    }

    public final void LIZIZ(C17SQ c17sq) {
        byte[] bArrLJFF;
        C17SL c17sl = (C17SL) this.h.LJIIJ(Reflection.getOrCreateKotlinClass(C17SL.class), CenterServiceType.CENTER_SERVICE);
        C17SM c17sm = new C17SM();
        c17sm.LIZJ();
        if (c17sq != null) {
            bArrLJFF = C21095817aD.LJFF(c17sq);
        } else {
            bArrLJFF = null;
        }
        c17sm.LIZLLL(bArrLJFF);
        RxUtilKt.LIZIZ(c17sl.load(c17sm).subscribe(), this.k);
    }

    public RedPacketIconModelLoadService(RedPacketScope redPacketScope, RedPacketViewModel viewModel, C17QR redPacketDressService, InterfaceC1628150sMU stiService, InterfaceC1642330sjM roomDataService, RedPacketHybridService redPackerHybridService, RedPacketRepository redPacketRepository, InterfaceC21093617Zr rpcService, LuckyBoxClientService clientService, InterfaceC1641580si9 messageService) {
        Intrinsics.checkNotNullParameter(redPacketScope, "redPacketScope");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(redPacketDressService, "redPacketDressService");
        Intrinsics.checkNotNullParameter(stiService, "stiService");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(redPackerHybridService, "redPackerHybridService");
        Intrinsics.checkNotNullParameter(redPacketRepository, "redPacketRepository");
        Intrinsics.checkNotNullParameter(rpcService, "rpcService");
        Intrinsics.checkNotNullParameter(clientService, "clientService");
        Intrinsics.checkNotNullParameter(messageService, "messageService");
        this.a = redPacketScope;
        this.b = viewModel;
        this.c = redPacketDressService;
        this.d = stiService;
        this.e = roomDataService;
        this.f = redPackerHybridService;
        this.g = redPacketRepository;
        this.h = rpcService;
        this.i = clientService;
        this.j = messageService;
        this.k = new CompositeDisposable();
    }
}
