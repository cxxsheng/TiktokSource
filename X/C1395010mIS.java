package X;

import android.graphics.drawable.Drawable;
import com.ss.android.ugc.aweme.toolbar.ToolbarSection;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mIS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1395010mIS implements Comparable<C1395010mIS> {
    public static final /* synthetic */ int s = 0;
    public final C0RDW a;
    public final int b;
    public final int c;
    public final C2226908hE d;
    public final Drawable e;
    public final CharSequence f;
    public final CharSequence g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final Float k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f3310m;
    public final ToolbarSection n;
    public final int o;
    public final boolean p;
    public final boolean q;
    public final boolean r;

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int i;
        int i2;
        int i3;
        int i4;
        int iHashCode5 = this.a.hashCode() + this.b + this.c;
        C2226908hE c2226908hE = this.d;
        int iHashCode6 = 0;
        if (c2226908hE != null) {
            iHashCode = c2226908hE.hashCode();
        } else {
            iHashCode = 0;
        }
        int i5 = iHashCode5 + iHashCode;
        Drawable drawable = this.e;
        if (drawable != null) {
            iHashCode2 = drawable.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i6 = i5 + iHashCode2;
        CharSequence charSequence = this.f;
        if (charSequence != null) {
            iHashCode3 = charSequence.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i7 = i6 + iHashCode3;
        CharSequence charSequence2 = this.g;
        if (charSequence2 != null) {
            iHashCode4 = charSequence2.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i8 = i7 + iHashCode4;
        int i9 = 1231;
        if (this.h) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i10 = i8 + i + this.o;
        if (this.i) {
            i2 = 1231;
        } else {
            i2 = 1237;
        }
        int i11 = i10 + i2;
        if (this.f3310m) {
            i3 = 1231;
        } else {
            i3 = 1237;
        }
        int i12 = i11 + i3;
        if (this.j) {
            i4 = 1231;
        } else {
            i4 = 1237;
        }
        int i13 = i12 + i4;
        Float f = this.k;
        if (f != null) {
            iHashCode6 = f.hashCode();
        }
        int i14 = i13 + iHashCode6;
        if (!this.p) {
            i9 = 1237;
        }
        return i14 + i9;
    }

    public final String toString() {
        return "ToolbarModel: id:" + this.a + ", position:" + this.b + ", icon:" + this.c + ", desc:" + this.d + ", title:" + ((Object) this.f) + ", contentDesc:" + ((Object) this.g) + ", state:" + this.o + ", showLoading:" + this.h + ", showIconAnimator:" + this.i + ", alwaysShow:" + this.j + ", descAlpha:" + this.k + ", notifyItem:" + this.p;
    }

    @Override // java.lang.Comparable
    public final int compareTo(C1395010mIS c1395010mIS) {
        C1395010mIS other = c1395010mIS;
        Intrinsics.checkNotNullParameter(other, "other");
        return this.b - other.b;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C1395010mIS)) {
            return false;
        }
        C1395010mIS c1395010mIS = (C1395010mIS) obj;
        if (!Intrinsics.areEqual(this.a, c1395010mIS.a) || this.b != c1395010mIS.b || this.c != c1395010mIS.c || !Intrinsics.areEqual(this.d, c1395010mIS.d) || !Intrinsics.areEqual(this.e, c1395010mIS.e) || !Intrinsics.areEqual(this.f, c1395010mIS.f) || !Intrinsics.areEqual(this.g, c1395010mIS.g) || this.h != c1395010mIS.h || this.o != c1395010mIS.o || this.j != c1395010mIS.j || !Intrinsics.areEqual(this.k, c1395010mIS.k) || this.l != c1395010mIS.l || this.i != c1395010mIS.i || this.f3310m != c1395010mIS.f3310m || this.n != c1395010mIS.n || this.p != c1395010mIS.p) {
            return false;
        }
        return true;
    }

    public C1395010mIS(C0RDW id, int i, int i2, C2226908hE c2226908hE, Drawable drawable, CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2, boolean z3, Float f, int i3, boolean z4, ToolbarSection section, int i4, boolean z5, boolean z6, String provideLottieAnimation) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(provideLottieAnimation, "provideLottieAnimation");
        this.a = id;
        this.b = i;
        this.c = i2;
        this.d = c2226908hE;
        this.e = drawable;
        this.f = charSequence;
        this.g = charSequence2;
        this.h = z;
        this.i = z2;
        this.j = z3;
        this.k = f;
        this.l = i3;
        this.f3310m = z4;
        this.n = section;
        this.o = i4;
        this.p = z5;
        this.q = z6;
        this.r = false;
    }
}
