package X;

/* renamed from: X.0mNl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1398300mNl extends AbstractC1398310mNm {
    public final long LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1398300mNl) && this.LIZ == ((C1398300mNl) obj).LIZ;
    }

    public final int hashCode() {
        long j = this.LIZ;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        return String.valueOf(this.LIZ);
    }

    public C1398300mNl(long j) {
        this.LIZ = j;
    }
}
