package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WUd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C828200WUd implements Comparable<C828200WUd> {
    public final long a;
    public boolean c;
    public int d;
    public int e;
    public String f;
    public String g;
    public long h;
    public String b = "";
    public int i = -1;
    public int j = -1;

    public final int hashCode() {
        return Long.valueOf(this.a).hashCode();
    }

    public C828200WUd(long j) {
        this.a = j;
    }

    @Override // java.lang.Comparable
    public final int compareTo(C828200WUd c828200WUd) {
        C828200WUd another = c828200WUd;
        Intrinsics.checkNotNullParameter(another, "another");
        long j = this.h;
        long j2 = another.h;
        if (j > j2) {
            return -1;
        }
        if (j < j2) {
            return 1;
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof C828200WUd) && this.a == ((C828200WUd) obj).a) {
            return true;
        }
        return false;
    }
}
