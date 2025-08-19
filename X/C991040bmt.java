package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bmt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C991040bmt implements Comparable<C991040bmt> {
    public final InterfaceC991150bn4 a;
    public final String b;
    public final int c;
    public final boolean d;
    public final int e;

    public final int hashCode() {
        return this.b.hashCode();
    }

    public C991040bmt(InterfaceC991150bn4 interfaceC991150bn4) {
        String uniqueId = interfaceC991150bn4.getUniqueId();
        int iLJ = interfaceC991150bn4.LJ();
        int iPriority = interfaceC991150bn4.priority();
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        this.a = interfaceC991150bn4;
        this.b = uniqueId;
        this.c = iLJ;
        this.d = false;
        this.e = iPriority;
    }

    @Override // java.lang.Comparable
    public final int compareTo(C991040bmt c991040bmt) {
        C991040bmt other = c991040bmt;
        Intrinsics.checkNotNullParameter(other, "other");
        if (this.d) {
            return -1;
        }
        int i = this.e;
        int i2 = other.e;
        if (i != i2) {
            return i - i2;
        }
        return this.c - other.c;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C991040bmt)) {
            return false;
        }
        return Intrinsics.areEqual(this.b, ((C991040bmt) obj).b);
    }
}
