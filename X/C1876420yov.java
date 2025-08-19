package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yov, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1876420yov implements InterfaceC1876770ypU {
    public final InterfaceC1876430yow LIZ;
    public final InterfaceC1876440yox LIZIZ;
    public final String LIZJ;

    @Override // X.InterfaceC1876850ypc
    public final void LIZ() {
    }

    @Override // X.InterfaceC1876770ypU
    public final InterfaceC1876410you LIZIZ() {
        return new C1876370yoq(this);
    }

    public C1876420yov(InterfaceC1876460yoz dependEffectPlatform, InterfaceC1876460yoz netWorkClient, String origin) {
        Intrinsics.checkNotNullParameter(dependEffectPlatform, "dependEffectPlatform");
        Intrinsics.checkNotNullParameter(netWorkClient, "netWorkClient");
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.LIZ = dependEffectPlatform;
        this.LIZIZ = netWorkClient;
        this.LIZJ = origin;
    }
}
