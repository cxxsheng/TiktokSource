package X;

import Y.AObjectS521S0100000_43;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16kp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20906816kp implements InterfaceC20888816hv {
    public final InterfaceC20900716jq a;
    public final InterfaceC20923716nY b;
    public final C20895516j0 c;
    public final String d;
    public final Lazy e;

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAnchorComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.d;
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

    public C20906816kp(InterfaceC20900716jq context, InterfaceC20923716nY rtcManager, C20895516j0 bizDataContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rtcManager, "rtcManager");
        Intrinsics.checkNotNullParameter(bizDataContext, "bizDataContext");
        this.a = context;
        this.b = rtcManager;
        this.c = bizDataContext;
        this.d = "DoubleSwitchToLinkImpl";
        this.e = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 169));
    }
}
