package X;

import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FJs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C392330FJs implements InterfaceC389360F8h {
    public int a;
    public float b = 1.0f;
    public float c = 1.0f;
    public float d = 1.0f;
    public float e;
    public float f;
    public float g;
    public long h;
    public long i;
    public float j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f1547m;
    public long n;
    public InterfaceC388400F4p o;
    public boolean p;
    public int q;
    public InterfaceC371120Ea3 r;
    public AbstractC389370F8i s;

    public final /* synthetic */ long LIZLLL(float f) {
        return C0F05.LIZIZ(this, f);
    }

    @Override // X.InterfaceC371120Ea3
    public final /* synthetic */ long LJJII(long j) {
        return C386950Eza.LIZJ(this, j);
    }

    @Override // X.InterfaceC371120Ea3
    public final /* synthetic */ int LJJIJIIJIL(float f) {
        return C386950Eza.LIZ(f, this);
    }

    @Override // X.InterfaceC371120Ea3
    public final /* synthetic */ float LJJIJIL(long j) {
        return C386950Eza.LIZIZ(this, j);
    }

    @Override // X.InterfaceC371130Ea4
    public final /* synthetic */ float LJJJIL(long j) {
        return C0F05.LIZ(this, j);
    }

    @Override // X.InterfaceC371120Ea3
    public final float getDensity() {
        return this.r.getDensity();
    }

    @Override // X.InterfaceC371130Ea4
    public final float getFontScale() {
        return this.r.getFontScale();
    }

    public C392330FJs() {
        long j = C0F5Q.LIZ;
        this.h = j;
        this.i = j;
        this.f1547m = 8.0f;
        this.n = C0F73.LIZIZ;
        this.o = C0F40.LIZ;
        this.q = 0;
        int i = C387000Ezf.LIZLLL;
        this.r = new C373280EdX(1.0f, 1.0f);
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJJLIIIJJIZ(float f) {
        return f * getDensity();
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJLJL(int i) {
        return i / getDensity();
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJLJLJ(float f) {
        return f / getDensity();
    }

    @Override // X.InterfaceC389360F8h
    public final void LIZJ(int i) {
        if (this.q != i) {
            this.a |= 32768;
            this.q = i;
        }
    }

    @Override // X.InterfaceC389360F8h
    public final void LJFF(float f) {
        if (this.j != f) {
            this.a |= 256;
            this.j = f;
        }
    }

    @Override // X.InterfaceC389360F8h
    public final void LJI(float f) {
        if (this.k != f) {
            this.a |= 512;
            this.k = f;
        }
    }

    @Override // X.InterfaceC389360F8h
    public final void LJII(float f) {
        if (this.l != f) {
            this.a |= 1024;
            this.l = f;
        }
    }

    @Override // X.InterfaceC389360F8h
    public final void LJIIJ(float f) {
        if (this.f1547m != f) {
            this.a |= 2048;
            this.f1547m = f;
        }
    }

    @Override // X.InterfaceC389360F8h
    public final void LJIILIIL(boolean z) {
        if (this.p != z) {
            this.a |= 16384;
            this.p = z;
        }
    }

    @Override // X.InterfaceC371120Ea3
    public final long LJJIIZI(float f) {
        return LIZLLL(LJLJLJ(f));
    }

    @Override // X.InterfaceC389360F8h
    public final void LJJJLIIL(float f) {
        if (this.g != f) {
            this.a |= 32;
            this.g = f;
        }
    }

    @Override // X.InterfaceC389360F8h
    public final void setAlpha(float f) {
        if (this.d != f) {
            this.a |= 4;
            this.d = f;
        }
    }

    @Override // X.InterfaceC389360F8h
    public final void setScaleX(float f) {
        if (this.b != f) {
            this.a |= 1;
            this.b = f;
        }
    }

    @Override // X.InterfaceC389360F8h
    public final void setScaleY(float f) {
        if (this.c != f) {
            this.a |= 2;
            this.c = f;
        }
    }

    @Override // X.InterfaceC389360F8h
    public final void setTranslationX(float f) {
        if (this.e != f) {
            this.a |= 8;
            this.e = f;
        }
    }

    @Override // X.InterfaceC389360F8h
    public final void setTranslationY(float f) {
        if (this.f != f) {
            this.a |= 16;
            this.f = f;
        }
    }

    @Override // X.InterfaceC389360F8h
    public final void LJIIIZ(AbstractC389370F8i abstractC389370F8i) {
        if (!Intrinsics.areEqual(this.s, abstractC389370F8i)) {
            this.a |= 131072;
            this.s = abstractC389370F8i;
        }
    }

    @Override // X.InterfaceC389360F8h
    public final void LJIIZILJ(long j) {
        long j2 = this.i;
        int i = C0FBA.LJIIIIZZ;
        if (!ULong.m2047equalsimpl0(j2, j)) {
            this.a |= 128;
            this.i = j;
        }
    }

    @Override // X.InterfaceC389360F8h
    public final void LJIL(long j) {
        long j2 = this.n;
        int i = C0F73.LIZJ;
        if (j2 != j) {
            this.a |= 4096;
            this.n = j;
        }
    }

    @Override // X.InterfaceC389360F8h
    public final void LJJIFFI(InterfaceC388400F4p interfaceC388400F4p) {
        if (!Intrinsics.areEqual(this.o, interfaceC388400F4p)) {
            this.a |= 8192;
            this.o = interfaceC388400F4p;
        }
    }

    @Override // X.InterfaceC389360F8h
    public final void LJJLIIIJ(long j) {
        long j2 = this.h;
        int i = C0FBA.LJIIIIZZ;
        if (!ULong.m2047equalsimpl0(j2, j)) {
            this.a |= 64;
            this.h = j;
        }
    }
}
