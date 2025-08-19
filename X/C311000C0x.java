package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C0x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C311000C0x implements InterfaceC311280C1z {
    public final InterfaceC311070C1e LIZ;

    public C311000C0x(InterfaceC311070C1e provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ = provider;
    }

    @Override // X.InterfaceC311280C1z
    public final boolean LIZ(C0C1L item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (!(item instanceof C0C15) && !(item instanceof C309770ByO)) {
            if (!(item instanceof C0C1E) && !(item instanceof C309780ByP)) {
                if (item instanceof C0C1F) {
                    return !this.LIZ.isFollowed();
                }
                if (item instanceof C0C1C) {
                    return this.LIZ.isFollowed();
                }
                if (item instanceof C310950C0s) {
                    return this.LIZ.LIZ();
                }
                if (item instanceof C0C14) {
                    return this.LIZ.LIZJ();
                }
                if (!(item instanceof C0C1G)) {
                    return true;
                }
                return this.LIZ.LIZIZ();
            }
            return this.LIZ.isMute();
        }
        return !this.LIZ.isMute();
    }
}
