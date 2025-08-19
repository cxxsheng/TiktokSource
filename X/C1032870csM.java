package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dependence.beauty.utils.ImageUrlModel;

/* renamed from: X.0csM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1032870csM implements Comparable<C1032870csM>, Cloneable {
    public ImageUrlModel c;
    public boolean f;
    public int g;
    public boolean h;
    public int a = 4;
    public int b = R.drawable.__res_0x7f085d44;
    public InterfaceC1032840csJ e = null;
    public boolean d = true;

    public final int hashCode() {
        return this.a;
    }

    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final C1032870csM clone() {
        C1032870csM c1032870csM = (C1032870csM) super.clone();
        c1032870csM.a = this.a;
        c1032870csM.b = this.b;
        c1032870csM.e = this.e;
        c1032870csM.g = this.g;
        c1032870csM.c = this.c;
        c1032870csM.d = this.d;
        c1032870csM.f = this.f;
        c1032870csM.h = this.h;
        return c1032870csM;
    }

    @Override // java.lang.Comparable
    public final int compareTo(C1032870csM c1032870csM) {
        return Integer.compare(this.a, c1032870csM.a);
    }

    public C1032870csM(int i) {
        this.g = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1032870csM)) {
            return false;
        }
        C1032870csM c1032870csM = (C1032870csM) obj;
        if (this.a == c1032870csM.a && this.b == c1032870csM.b && this.g == c1032870csM.g && this.d == c1032870csM.d && this.c == c1032870csM.c) {
            return true;
        }
        return false;
    }
}
