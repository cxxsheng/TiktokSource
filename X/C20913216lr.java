package X;

import com.bytedance.android.live.revlink.link.domain.service.RevLinkDomainAnchorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16lr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20913216lr implements InterfaceC20888816hv {
    public final InterfaceC20900716jq a;
    public final RevLinkDomainAnchorService b;
    public final String c;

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
        return this.c;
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

    public C20913216lr(InterfaceC20900716jq context, RevLinkDomainAnchorService domainService) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(domainService, "domainService");
        this.a = context;
        this.b = domainService;
        this.c = "MultiFollowState";
    }
}
