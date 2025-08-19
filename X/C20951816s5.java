package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16s5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20951816s5 implements InterfaceC20888816hv, InterfaceC20978916wS<Map<String, ? extends C776970UTc>> {
    public final InterfaceC20873116fO a;
    public final InterfaceC20900716jq b;
    public final boolean c;
    public final String d;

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
    public final InterfaceC20901616jz getContext() {
        return this.b;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.b;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900716jq getContext() {
        return this.b;
    }

    public C20951816s5(InterfaceC20873116fO rtcDataContext, InterfaceC20900716jq context) {
        Intrinsics.checkNotNullParameter(rtcDataContext, "rtcDataContext");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = rtcDataContext;
        this.b = context;
        this.c = !C0Q74.LIZ.LIZ();
        this.d = "MainBackupStreamSnapShot";
    }
}
