package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16vW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20973116vW implements InterfaceC20889516i2 {
    public final InterfaceC20900516jo a;

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    public C20973116vW(InterfaceC20900516jo context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
    }
}
