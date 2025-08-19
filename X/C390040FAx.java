package X;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0FAx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C390040FAx extends C0FB7 implements Iterable<C0FB7>, KMappedMarker {
    public final String a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final List<AbstractC19916112pQ> i;
    public final List<C0FB7> j;

    @Override // java.lang.Iterable
    public final Iterator<C0FB7> iterator() {
        return new C0FB1(this);
    }

    public C390040FAx() {
        this("", 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, C19916312pS.LIZ, CollectionsKt__CollectionsKt.emptyList());
    }

    public final int hashCode() {
        return (((((((((((((((((this.a.hashCode() * 31) + Float.floatToIntBits(this.b)) * 31) + Float.floatToIntBits(this.c)) * 31) + Float.floatToIntBits(this.d)) * 31) + Float.floatToIntBits(this.e)) * 31) + Float.floatToIntBits(this.f)) * 31) + Float.floatToIntBits(this.g)) * 31) + Float.floatToIntBits(this.h)) * 31) + this.i.hashCode()) * 31) + this.j.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C390040FAx)) {
            return false;
        }
        C390040FAx c390040FAx = (C390040FAx) obj;
        if (Intrinsics.areEqual(this.a, c390040FAx.a) && this.b == c390040FAx.b && this.c == c390040FAx.c && this.d == c390040FAx.d && this.e == c390040FAx.e && this.f == c390040FAx.f && this.g == c390040FAx.g && this.h == c390040FAx.h && Intrinsics.areEqual(this.i, c390040FAx.i) && Intrinsics.areEqual(this.j, c390040FAx.j)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C390040FAx(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, List<? extends AbstractC19916112pQ> list, List<? extends C0FB7> list2) {
        this.a = str;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = f5;
        this.g = f6;
        this.h = f7;
        this.i = list;
        this.j = list2;
    }
}
