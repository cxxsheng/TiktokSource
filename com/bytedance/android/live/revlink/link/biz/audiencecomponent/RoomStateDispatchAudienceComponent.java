package com.bytedance.android.live.revlink.link.biz.audiencecomponent;

import X.C17AR;
import X.C20888416hr;
import X.C20977616wF;
import X.C21041417Fp;
import X.C21041517Fq;
import X.InterfaceC20883516h4;
import X.InterfaceC20900516jo;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class RoomStateDispatchAudienceComponent implements InterfaceC20883516h4 {
    public final InterfaceC20900516jo a;
    public final CompositeDisposable b;
    public final String c;
    public C20977616wF d;
    public boolean e;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAudienceComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.c;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900516jo getContext() {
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
    public final void LIZIZ() {
        DisposableKt.bind(C17AR.LJIIIIZZ(this.a.W1(), new RoomStateDispatchAudienceComponent$attach$1(this)), this.b);
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        this.e = true;
        C21041517Fq c21041517FqLIZ = C21041417Fp.LIZ(1, null, false, false, false, false, 0, false, false, null, 2046);
        this.a.y().cm0().setValue(c21041517FqLIZ);
        this.a.LLJJIJIL().Lo(c21041517FqLIZ);
        C20888416hr c20888416hr = new C20888416hr();
        c20888416hr.LJ = 2;
        this.a.LLJJIJIL().Kh1(c20888416hr);
        this.a.y().qj1().setValue(c20888416hr);
        this.b.clear();
    }

    public RoomStateDispatchAudienceComponent(InterfaceC20900516jo context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = new CompositeDisposable();
        this.c = "MultiRoomStateDispatchAudienceComponent";
    }
}
