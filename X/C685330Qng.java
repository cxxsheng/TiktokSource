package X;

import android.text.TextUtils;

/* renamed from: X.0Qng, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public class C685330Qng implements Comparable<C685330Qng>, Cloneable {
    public final int a;
    public int b;
    public int c;
    public C2226908hE d;
    public boolean e;
    public final AbstractC685480Qnv f;
    public InterfaceC685230QnW g;
    public boolean h;
    public boolean i;
    public int j;
    public InterfaceC685500Qnx k;
    public InterfaceC685390Qnm l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2041m;
    public boolean n;
    public String o;
    public int p;
    public boolean q;
    public int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f2042t;
    public int u;

    public int hashCode() {
        return this.a;
    }

    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final C685330Qng clone() {
        C685330Qng c685330Qng = new C685330Qng(this.a, this.c, this.f, this.j, this.q);
        c685330Qng.d = this.d;
        c685330Qng.e = this.e;
        c685330Qng.h = this.h;
        c685330Qng.i = this.i;
        c685330Qng.n = this.n;
        c685330Qng.k = this.k;
        c685330Qng.g = this.g;
        c685330Qng.o = this.o;
        c685330Qng.p = this.p;
        c685330Qng.b = this.b;
        c685330Qng.f2041m = this.f2041m;
        c685330Qng.l = this.l;
        c685330Qng.r = this.r;
        c685330Qng.u = this.u;
        c685330Qng.s = this.s;
        return c685330Qng;
    }

    @Override // java.lang.Comparable
    public final int compareTo(C685330Qng c685330Qng) {
        return Integer.compare(this.b, c685330Qng.b);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C685330Qng)) {
            return false;
        }
        C685330Qng c685330Qng = (C685330Qng) obj;
        if (this.a == c685330Qng.a && this.c == c685330Qng.c && this.j == c685330Qng.j && this.e == c685330Qng.e && this.d == c685330Qng.d && TextUtils.equals(c685330Qng.o, this.o)) {
            return true;
        }
        return false;
    }

    public C685330Qng(int i, int i2, AbstractC685480Qnv abstractC685480Qnv, int i3, boolean z) {
        this(i, i2, abstractC685480Qnv, i3, true, z);
    }

    public C685330Qng(int i, int i2, AbstractC685480Qnv abstractC685480Qnv, int i3, boolean z, boolean z2) {
        this(i, i2, abstractC685480Qnv, i3, z, (C685220QnV) null, z2);
    }

    public C685330Qng(int i, int i2, AbstractC685480Qnv abstractC685480Qnv, int i3, boolean z, int i4, boolean z2) {
        this.e = true;
        this.f2041m = true;
        this.n = true;
        this.o = "";
        this.p = -1;
        this.s = true;
        this.a = i;
        this.b = i;
        this.c = i2;
        this.f = abstractC685480Qnv;
        this.j = z2 ? i3 : -1;
        this.r = i3;
        this.e = z;
        this.g = null;
        this.p = i4;
        this.q = z2;
    }

    public C685330Qng(int i, int i2, AbstractC685480Qnv abstractC685480Qnv, int i3, boolean z, C685220QnV c685220QnV, boolean z2) {
        this.e = true;
        this.f2041m = true;
        this.n = true;
        this.o = "";
        this.p = -1;
        this.s = true;
        this.a = i;
        this.b = i;
        this.c = i2;
        this.f = abstractC685480Qnv;
        this.j = z2 ? i3 : -1;
        this.r = i3;
        this.e = z;
        this.g = c685220QnV;
        this.p = i3;
        this.q = z2;
    }
}
