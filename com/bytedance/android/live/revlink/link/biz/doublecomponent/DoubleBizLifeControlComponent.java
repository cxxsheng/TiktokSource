package com.bytedance.android.live.revlink.link.biz.doublecomponent;

import X.AbstractC20894516iq;
import X.C14P7;
import X.C20866316eI;
import X.C20895516j0;
import X.C20899816jh;
import X.C20900316jm;
import X.C20906816kp;
import X.C20908116l2;
import X.C20924616nh;
import X.C20931516oo;
import X.C21198317qk;
import X.C2482709hO;
import X.C2482809hP;
import X.InterfaceC1641590siA;
import X.InterfaceC20888816hv;
import X.InterfaceC20894716is;
import X.InterfaceC20900716jq;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20905016kX;
import X.InterfaceC20920216mz;
import X.InterfaceC20923716nY;
import Y.AConsumerS130S0100000_43;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorJoinChannelResultBridge;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class DoubleBizLifeControlComponent extends C20908116l2 implements InterfaceC20888816hv {
    public final InterfaceC20900716jq a;
    public final InterfaceC1641590siA b;
    public final DoubleBizLifeControlOperationComponent c;
    public final C20906816kp d;
    public final C20895516j0 e;
    public final String f;
    public final CompositeDisposable g;
    public final int h;
    public final int i;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAnchorComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.f;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900716jq getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        LinkState linkState = LinkState.FINISH_FAILED;
        LinkState value = this.e.a.getValue();
        if (value == null) {
            value = LinkState.DISABLED;
        }
        if (linkState.compareTo(value) <= 0 && !this.e.g) {
            this.c.LIZ("finish_pk");
        }
        InterfaceC20920216mz interfaceC20920216mzLIZJ = C20900316jm.LIZJ(this);
        if (interfaceC20920216mzLIZJ != null) {
            interfaceC20920216mzLIZJ.Xd1(1, this);
        }
        this.g.clear();
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        InterfaceC1641590siA interfaceC1641590siA = this.b;
        C2482709hO c2482709hO = C2482709hO.LJFF;
        DisposableKt.bind(interfaceC1641590siA.i91(C2482809hP.LIZIZ(c2482709hO), false, null).subscribe(new AConsumerS130S0100000_43((Function1) new DoubleBizLifeControlComponent$attach$1(this), 671)), this.g);
        DisposableKt.bind(this.b.i91(C2482809hP.LIZ(c2482709hO), false, null).subscribe(new AConsumerS130S0100000_43((Function1) new DoubleBizLifeControlComponent$attach$2(this), 672)), this.g);
        InterfaceC20920216mz interfaceC20920216mzLIZJ = C20900316jm.LIZJ(this);
        if (interfaceC20920216mzLIZJ != null) {
            interfaceC20920216mzLIZJ.hC(1, this);
        }
    }

    @Override // X.C20908116l2, X.InterfaceC20957416sz
    public final void d(final C20931516oo finishParams) {
        Intrinsics.checkNotNullParameter(finishParams, "finishParams");
        super.d(finishParams);
        this.e.a.setValue(LinkState.FINISH_SUCCEED);
        this.c.LJI(finishParams.LIZJ, new AbstractC20894516iq(finishParams) { // from class: X.16kW
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("FinishSuccess", C20904816kV.LIZ(finishParams));
                Intrinsics.checkNotNullParameter(finishParams, "param");
            }
        });
    }

    @Override // X.C20908116l2, X.InterfaceC20957416sz
    public final void o(C14P7 joinChannelParams, Throwable th) {
        Intrinsics.checkNotNullParameter(joinChannelParams, "joinChannelParams");
        super.o(joinChannelParams, th);
        InterfaceC20894716is interfaceC20894716isLJIIJ = C20900316jm.LJJLIIIIJ(this).LJIIJ();
        if (interfaceC20894716isLJIIJ != null) {
            interfaceC20894716isLJIIJ.S81(new AbstractC20894516iq() { // from class: X.16kT
            });
        }
        this.c.LJII();
    }

    @Override // X.C20908116l2, X.InterfaceC20957416sz
    public final void F(C14P7 joinChannelParams, ExtraResponse<IAnchorJoinChannelResultBridge, Extra> response) {
        boolean z;
        InterfaceC20905016kX interfaceC20905016kXLLJILLL;
        Intrinsics.checkNotNullParameter(joinChannelParams, "joinChannelParams");
        Intrinsics.checkNotNullParameter(response, "response");
        super.F(joinChannelParams, response);
        this.e.a.setValue(LinkState.SELF_JOIN_SUCCEED);
        this.a.LLJJIJIL().RJ(new C20899816jh(7));
        this.e.a.setValue(LinkState.TURN_ON_ENGINE);
        this.a.LLJJIJIL().jG0();
        InterfaceC20923716nY interfaceC20923716nYLJIIJ = C20900316jm.LJIIJ(this);
        if (interfaceC20923716nYLJIIJ != null && (interfaceC20905016kXLLJILLL = interfaceC20923716nYLJIIJ.LLJILLL()) != null) {
            interfaceC20905016kXLLJILLL.LIZ("join_channel");
        }
        C20924616nh c20924616nhLJJIIJZLJL = C20900316jm.LJJIIJZLJL(this);
        c20924616nhLJJIIJZLJL.getClass();
        c20924616nhLJJIIJZLJL.l = System.currentTimeMillis();
        InterfaceC20923716nY interfaceC20923716nYLJIIJ2 = C20900316jm.LJIIJ(this);
        if (interfaceC20923716nYLJIIJ2 != null && interfaceC20923716nYLJIIJ2.LJJLL()) {
            z = true;
        } else {
            z = false;
        }
        C20866316eI.LIZ("pk", true, z);
    }

    @Override // X.C20908116l2, X.InterfaceC20957416sz
    public final void LLZZLLIL(final C20931516oo finishParams, Throwable th) {
        Intrinsics.checkNotNullParameter(finishParams, "finishParams");
        super.LLZZLLIL(finishParams, th);
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            if (apiServerException.getErrorCode() == 4004266) {
                C21198317qk.LIZIZ(apiServerException.getPrompt(), 0);
                C20900316jm.LJJJJI(this).LJJIII(null, true, (Exception) th);
                return;
            }
        }
        this.e.a.setValue(LinkState.FINISH_FAILED);
        this.c.LJI(finishParams.LIZJ, new AbstractC20894516iq(finishParams) { // from class: X.16kU
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("FinishFailed", C20904816kV.LIZ(finishParams));
                Intrinsics.checkNotNullParameter(finishParams, "param");
            }
        });
    }

    public DoubleBizLifeControlComponent(InterfaceC20900716jq context, InterfaceC1641590siA messageService, DoubleBizLifeControlOperationComponent operationComponent, C20906816kp switchToLinkImpl, C20895516j0 bizDataContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(messageService, "messageService");
        Intrinsics.checkNotNullParameter(operationComponent, "operationComponent");
        Intrinsics.checkNotNullParameter(switchToLinkImpl, "switchToLinkImpl");
        Intrinsics.checkNotNullParameter(bizDataContext, "bizDataContext");
        this.a = context;
        this.b = messageService;
        this.c = operationComponent;
        this.d = switchToLinkImpl;
        this.e = bizDataContext;
        this.f = "DoubleBizLifeControlComponent";
        this.g = new CompositeDisposable();
        this.h = 2;
        this.i = 1;
    }
}
