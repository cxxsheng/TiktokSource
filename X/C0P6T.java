package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P6T, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P6T implements InterfaceC20993016yj {
    public static final /* synthetic */ int b = 0;
    public final C641880Ozn a;

    @Override // X.InterfaceC20993016yj, X.InterfaceC406280Fpf
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public C641880Ozn LIZ() {
        return this.a;
    }

    @Override // X.InterfaceC20993016yj
    public C0P7I LLIILZL() {
        C641800Ozf c641800Ozf = LIZ().LIZ;
        if (c641800Ozf != null) {
            return new C643620P6f(c641800Ozf);
        }
        return null;
    }

    @Override // X.InterfaceC20993016yj
    public C0P7I LLJJI() {
        C641800Ozf c641800Ozf = LIZ().LIZJ;
        if (c641800Ozf != null) {
            return new C643620P6f(c641800Ozf);
        }
        return null;
    }

    @Override // X.InterfaceC20993016yj
    public C0P7I getRight() {
        C641800Ozf c641800Ozf = LIZ().LIZIZ;
        if (c641800Ozf != null) {
            return new C643620P6f(c641800Ozf);
        }
        return null;
    }

    public C0P6T(C641880Ozn real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.a = real;
    }

    @Override // X.InterfaceC20993016yj
    public void LJJIJIIJI(C0P7I c0p7i) {
        Object objLIZ;
        C641880Ozn c641880OznLIZ = LIZ();
        C641800Ozf c641800Ozf = null;
        if (c0p7i != null) {
            objLIZ = c0p7i.LIZ();
        } else {
            objLIZ = null;
        }
        if (objLIZ instanceof C641800Ozf) {
            c641800Ozf = (C641800Ozf) objLIZ;
        }
        c641880OznLIZ.LIZIZ = c641800Ozf;
    }

    @Override // X.InterfaceC20993016yj
    public void LLLF(C0P7I c0p7i) {
        Object objLIZ;
        C641880Ozn c641880OznLIZ = LIZ();
        C641800Ozf c641800Ozf = null;
        if (c0p7i != null) {
            objLIZ = c0p7i.LIZ();
        } else {
            objLIZ = null;
        }
        if (objLIZ instanceof C641800Ozf) {
            c641800Ozf = (C641800Ozf) objLIZ;
        }
        c641880OznLIZ.LIZJ = c641800Ozf;
    }

    @Override // X.InterfaceC20993016yj
    public void LLLFFI(C0P7I c0p7i) {
        Object objLIZ;
        C641880Ozn c641880OznLIZ = LIZ();
        C641800Ozf c641800Ozf = null;
        if (c0p7i != null) {
            objLIZ = c0p7i.LIZ();
        } else {
            objLIZ = null;
        }
        if (objLIZ instanceof C641800Ozf) {
            c641800Ozf = (C641800Ozf) objLIZ;
        }
        c641880OznLIZ.LIZ = c641800Ozf;
    }
}
