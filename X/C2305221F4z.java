package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F4z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2305221F4z implements InterfaceC2305191F4w {
    public static final /* synthetic */ int LIZLLL = 0;
    public final C1C0R LIZ;
    public final C1F52 LIZIZ;
    public final InterfaceC2305191F4w LIZJ;

    @Override // X.InterfaceC2305191F4w
    public final C2302791EyA get(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZJ.get(key);
    }

    public C2305221F4z(C1C0R c1c0r, C1F52 c1f52, InterfaceC2305191F4w interfaceC2305191F4w) {
        this.LIZ = c1c0r;
        this.LIZIZ = c1f52;
        this.LIZJ = interfaceC2305191F4w;
    }
}
