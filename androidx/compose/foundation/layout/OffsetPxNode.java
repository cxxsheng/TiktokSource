package androidx.compose.foundation.layout;

import X.C0F11;
import X.C0F3U;
import X.C0F4Z;
import X.C0FCX;
import X.C0FI0;
import X.C0FK7;
import X.C387380F0r;
import X.C391780FHp;
import X.InterfaceC371120Ea3;
import X.InterfaceC387300F0j;
import X.InterfaceC387420F0v;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS231S0300000_8;

/* loaded from: classes54.dex */
public final class OffsetPxNode extends C0FK7 implements C0FI0 {
    public Function1<? super InterfaceC371120Ea3, C387380F0r> n;
    public boolean o;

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

    public OffsetPxNode(Function1<? super InterfaceC371120Ea3, C387380F0r> function1, boolean z) {
        this.n = function1;
        this.o = z;
    }

    @Override // X.C0FI0
    public final InterfaceC387300F0j LJ(InterfaceC387420F0v interfaceC387420F0v, C0F3U c0f3u, long j) {
        C0FCX c0fcxLJJI = c0f3u.LJJI(j);
        return interfaceC387420F0v.LJJIL(c0fcxLJJI.a, c0fcxLJJI.b, MapsKt__MapsKt.emptyMap(), new ALambdaS231S0300000_8(this, interfaceC387420F0v, c0fcxLJJI, 4));
    }
}
