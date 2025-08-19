package X;

/* renamed from: X.0FIu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C392090FIu {
    public final long LIZ;

    public static final boolean LIZ(long j, long j2) {
        return j == j2;
    }

    public final int hashCode() {
        long j = this.LIZ;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        long j = this.LIZ;
        if (LIZ(j, 0L)) {
            return "Unspecified";
        }
        if (LIZ(j, 4294967296L)) {
            return "Sp";
        }
        if (LIZ(j, 8589934592L)) {
            return "Em";
        }
        return "Invalid";
    }

    public final boolean equals(Object obj) {
        long j = this.LIZ;
        if (!(obj instanceof C392090FIu) || j != ((C392090FIu) obj).LIZ) {
            return false;
        }
        return true;
    }
}
