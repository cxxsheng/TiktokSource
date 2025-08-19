package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i5u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1233470i5u {

    @SerializedName("labelName")
    public final String LIZ;

    @SerializedName("timestamp")
    public final long LIZIZ;
    public final transient C1235020i8P LIZJ;
    public transient C1233470i5u LIZLLL;
    public transient C1233470i5u LJ;
    public transient C1233470i5u LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1233470i5u)) {
            return false;
        }
        C1233470i5u c1233470i5u = (C1233470i5u) obj;
        return Intrinsics.areEqual(this.LIZ, c1233470i5u.LIZ) && this.LIZIZ == c1233470i5u.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1233470i5u.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1233470i5u.LIZLLL) && Intrinsics.areEqual(this.LJ, c1233470i5u.LJ) && Intrinsics.areEqual(this.LJFF, c1233470i5u.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str != null ? str.hashCode() : 0;
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        C1235020i8P c1235020i8P = this.LIZJ;
        int iHashCode2 = (i + (c1235020i8P != null ? c1235020i8P.hashCode() : 0)) * 31;
        C1233470i5u c1233470i5u = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (c1233470i5u != null ? c1233470i5u.hashCode() : 0)) * 31;
        C1233470i5u c1233470i5u2 = this.LJ;
        int iHashCode4 = (iHashCode3 + (c1233470i5u2 != null ? c1233470i5u2.hashCode() : 0)) * 31;
        C1233470i5u c1233470i5u3 = this.LJFF;
        return iHashCode4 + (c1233470i5u3 != null ? c1233470i5u3.hashCode() : 0);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append('@');
        sb.append(System.identityHashCode(this));
        return StringBuilderCache.release(sb);
    }

    public C1233470i5u(String str, long j, C1235020i8P c1235020i8P, C1233470i5u c1233470i5u, C1233470i5u c1233470i5u2, C1233470i5u c1233470i5u3) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = c1235020i8P;
        this.LIZLLL = c1233470i5u;
        this.LJ = c1233470i5u2;
        this.LJFF = c1233470i5u3;
    }
}
