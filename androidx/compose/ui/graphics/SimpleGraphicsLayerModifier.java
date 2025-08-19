package androidx.compose.ui.graphics;

import X.AbstractC389370F8i;
import X.C0F11;
import X.C0F3U;
import X.C0F4Z;
import X.C0F73;
import X.C0FBA;
import X.C0FCX;
import X.C0FI0;
import X.C0FK7;
import X.C391780FHp;
import X.InterfaceC387300F0j;
import X.InterfaceC387420F0v;
import X.InterfaceC388400F4p;
import X.InterfaceC389360F8h;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;

/* loaded from: classes54.dex */
public final class SimpleGraphicsLayerModifier extends C0FK7 implements C0FI0 {
    public AbstractC389370F8i A;
    public long B;
    public long C;
    public int D;
    public final Function1<? super InterfaceC389360F8h, Unit> E = new ALambdaS892S0100000_8(this, 57);
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public float f5068t;
    public float u;
    public float v;
    public float w;
    public long x;
    public InterfaceC388400F4p y;
    public boolean z;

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
        StringBuilder sb = new StringBuilder("SimpleGraphicsLayerModifier(scaleX=");
        sb.append(this.n);
        sb.append(", scaleY=");
        sb.append(this.o);
        sb.append(", alpha = ");
        sb.append(this.p);
        sb.append(", translationX=");
        sb.append(this.q);
        sb.append(", translationY=");
        sb.append(this.r);
        sb.append(", shadowElevation=");
        sb.append(this.s);
        sb.append(", rotationX=");
        sb.append(this.f5068t);
        sb.append(", rotationY=");
        sb.append(this.u);
        sb.append(", rotationZ=");
        sb.append(this.v);
        sb.append(", cameraDistance=");
        sb.append(this.w);
        sb.append(", transformOrigin=");
        sb.append((Object) C0F73.LIZJ(this.x));
        sb.append(", shape=");
        sb.append(this.y);
        sb.append(", clip=");
        sb.append(this.z);
        sb.append(", renderEffect=");
        sb.append(this.A);
        sb.append(", ambientShadowColor=");
        sb.append((Object) C0FBA.LJII(this.B));
        sb.append(", spotShadowColor=");
        sb.append((Object) C0FBA.LJII(this.C));
        sb.append(", compositingStrategy=");
        int i = this.D;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("CompositingStrategy(value=");
        sb2.append(i);
        sb2.append(')');
        sb.append((Object) StringBuilderCache.release(sb2));
        sb.append(')');
        return sb.toString();
    }

    @Override // X.C0FI0
    public final InterfaceC387300F0j LJ(InterfaceC387420F0v interfaceC387420F0v, C0F3U c0f3u, long j) {
        C0FCX c0fcxLJJI = c0f3u.LJJI(j);
        return interfaceC387420F0v.LJJIL(c0fcxLJJI.a, c0fcxLJJI.b, MapsKt__MapsKt.emptyMap(), new ALambdaS481S0200000_8(c0fcxLJJI, this, 31));
    }

    public SimpleGraphicsLayerModifier(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, long j, InterfaceC388400F4p interfaceC388400F4p, boolean z, AbstractC389370F8i abstractC389370F8i, long j2, long j3, int i) {
        this.n = f;
        this.o = f2;
        this.p = f3;
        this.q = f4;
        this.r = f5;
        this.s = f6;
        this.f5068t = f7;
        this.u = f8;
        this.v = f9;
        this.w = f10;
        this.x = j;
        this.y = interfaceC388400F4p;
        this.z = z;
        this.A = abstractC389370F8i;
        this.B = j2;
        this.C = j3;
        this.D = i;
    }
}
