package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FB0, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FB0 extends C0FB7 {
    public final String a;
    public final List<AbstractC19916112pQ> b;
    public final int c;
    public final C0F22 d;
    public final float e;
    public final C0F22 f;
    public final float g;
    public final float h;
    public final int i;
    public final int j;
    public final float k;
    public final float l;

    /* renamed from: m, reason: collision with root package name */
    public final float f1539m;
    public final float n;

    public final int hashCode() {
        int iHashCode;
        int iHashCode2 = ((this.a.hashCode() * 31) + this.b.hashCode()) * 31;
        C0F22 c0f22 = this.d;
        int iHashCode3 = 0;
        if (c0f22 != null) {
            iHashCode = c0f22.hashCode();
        } else {
            iHashCode = 0;
        }
        int iFloatToIntBits = (((iHashCode2 + iHashCode) * 31) + Float.floatToIntBits(this.e)) * 31;
        C0F22 c0f222 = this.f;
        if (c0f222 != null) {
            iHashCode3 = c0f222.hashCode();
        }
        return ((((((((((((((((((iFloatToIntBits + iHashCode3) * 31) + Float.floatToIntBits(this.g)) * 31) + Float.floatToIntBits(this.h)) * 31) + this.i) * 31) + this.j) * 31) + Float.floatToIntBits(this.k)) * 31) + Float.floatToIntBits(this.l)) * 31) + Float.floatToIntBits(this.f1539m)) * 31) + Float.floatToIntBits(this.n)) * 31) + this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0FB0.class != obj.getClass()) {
            return false;
        }
        C0FB0 c0fb0 = (C0FB0) obj;
        if (Intrinsics.areEqual(this.a, c0fb0.a) && Intrinsics.areEqual(this.d, c0fb0.d) && this.e == c0fb0.e && Intrinsics.areEqual(this.f, c0fb0.f) && this.g == c0fb0.g && this.h == c0fb0.h && this.i == c0fb0.i && this.j == c0fb0.j && this.k == c0fb0.k && this.l == c0fb0.l && this.f1539m == c0fb0.f1539m && this.n == c0fb0.n && this.c == c0fb0.c && Intrinsics.areEqual(this.b, c0fb0.b)) {
            return true;
        }
        return false;
    }

    public C0FB0(String str, List list, int i, C0F22 c0f22, float f, C0F22 c0f222, float f2, float f3, int i2, int i3, float f4, float f5, float f6, float f7) {
        this.a = str;
        this.b = list;
        this.c = i;
        this.d = c0f22;
        this.e = f;
        this.f = c0f222;
        this.g = f2;
        this.h = f3;
        this.i = i2;
        this.j = i3;
        this.k = f4;
        this.l = f5;
        this.f1539m = f6;
        this.n = f7;
    }
}
