package androidx.compose.ui.graphics;

import X.C0F11;
import X.C0F3U;
import X.C0F4Z;
import X.C0FCX;
import X.C0FI0;
import X.C0FK7;
import X.C391780FHp;
import X.InterfaceC387300F0j;
import X.InterfaceC387420F0v;
import X.InterfaceC389360F8h;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS481S0200000_8;

/* loaded from: classes54.dex */
public final class BlockGraphicsLayerModifier extends C0FK7 implements C0FI0 {
    public Function1<? super InterfaceC389360F8h, Unit> n;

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

    @Override // X.C0FK7
    public final boolean LJLLL() {
        return false;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BlockGraphicsLayerModifier(block=");
        sb.append(this.n);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public BlockGraphicsLayerModifier(Function1<? super InterfaceC389360F8h, Unit> function1) {
        this.n = function1;
    }

    @Override // X.C0FI0
    public final InterfaceC387300F0j LJ(InterfaceC387420F0v interfaceC387420F0v, C0F3U c0f3u, long j) {
        C0FCX c0fcxLJJI = c0f3u.LJJI(j);
        return interfaceC387420F0v.LJJIL(c0fcxLJJI.a, c0fcxLJJI.b, MapsKt__MapsKt.emptyMap(), new ALambdaS481S0200000_8(c0fcxLJJI, this, 30));
    }
}
