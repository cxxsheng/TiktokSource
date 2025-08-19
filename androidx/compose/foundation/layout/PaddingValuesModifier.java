package androidx.compose.foundation.layout;

import X.C0F11;
import X.C0F3U;
import X.C0F42;
import X.C0F4Z;
import X.C0FCX;
import X.C0FI0;
import X.C0FK7;
import X.C391780FHp;
import X.InterfaceC387050Ezk;
import X.InterfaceC387300F0j;
import X.InterfaceC387420F0v;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS231S0300000_8;

/* loaded from: classes54.dex */
public final class PaddingValuesModifier extends C0FK7 implements C0FI0 {
    public InterfaceC387050Ezk n;

    @Override // X.C0FI0
    public final /* synthetic */ int LJJJZ(C0F11 c0f11, C0F4Z c0f4z, int i) {
        return C391780FHp.LIZ(this, c0f11, c0f4z, i);
    }

    @Override // X.C0FI0
    public final /* synthetic */ int LJJLJ(C0F11 c0f11, C0F4Z c0f4z, int i) {
        return C391780FHp.LIZIZ(this, c0f11, c0f4z, i);
    }

    @Override // X.C0FI0
    public final /* synthetic */ int LJLIIL(C0F11 c0f11, C0F4Z c0f4z, int i) {
        return C391780FHp.LIZLLL(this, c0f11, c0f4z, i);
    }

    @Override // X.C0FI0
    public final /* synthetic */ int LJLILLLLZI(C0F11 c0f11, C0F4Z c0f4z, int i) {
        return C391780FHp.LIZJ(this, c0f11, c0f4z, i);
    }

    public PaddingValuesModifier(InterfaceC387050Ezk interfaceC387050Ezk) {
        this.n = interfaceC387050Ezk;
    }

    @Override // X.C0FI0
    public final InterfaceC387300F0j LJ(InterfaceC387420F0v interfaceC387420F0v, C0F3U c0f3u, long j) {
        float f = 0;
        if (Float.compare(this.n.LIZ(interfaceC387420F0v.getLayoutDirection()), f) >= 0 && Float.compare(this.n.LIZLLL(), f) >= 0 && Float.compare(this.n.LIZIZ(interfaceC387420F0v.getLayoutDirection()), f) >= 0 && Float.compare(this.n.LIZJ(), f) >= 0) {
            int iLJJIJIIJIL = interfaceC387420F0v.LJJIJIIJIL(this.n.LIZ(interfaceC387420F0v.getLayoutDirection())) + interfaceC387420F0v.LJJIJIIJIL(this.n.LIZIZ(interfaceC387420F0v.getLayoutDirection()));
            int iLJJIJIIJIL2 = interfaceC387420F0v.LJJIJIIJIL(this.n.LIZLLL()) + interfaceC387420F0v.LJJIJIIJIL(this.n.LIZJ());
            C0FCX c0fcxLJJI = c0f3u.LJJI(C0F42.LJI(-iLJJIJIIJIL, -iLJJIJIIJIL2, j));
            return interfaceC387420F0v.LJJIL(C0F42.LJFF(c0fcxLJJI.a + iLJJIJIIJIL, j), C0F42.LJ(c0fcxLJJI.b + iLJJIJIIJIL2, j), MapsKt__MapsKt.emptyMap(), new ALambdaS231S0300000_8(c0fcxLJJI, interfaceC387420F0v, this, 6));
        }
        "Padding must be non-negative".toString();
        throw new IllegalArgumentException("Padding must be non-negative");
    }
}
