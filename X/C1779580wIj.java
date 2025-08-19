package X;

import java.util.Objects;

/* renamed from: X.0wIj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1779580wIj {
    public final C1779600wIl LIZ;
    public final C1779600wIl LIZIZ;
    public final C1779610wIm LIZJ;

    public final int hashCode() {
        return (Objects.hashCode(this.LIZ) ^ Objects.hashCode(this.LIZIZ)) ^ Objects.hashCode(this.LIZJ);
    }

    public final String toString() {
        Object objValueOf;
        StringBuilder sb = new StringBuilder("[ ");
        sb.append(this.LIZ);
        sb.append(" , ");
        sb.append(this.LIZIZ);
        sb.append(" : ");
        C1779610wIm c1779610wIm = this.LIZJ;
        if (c1779610wIm == null) {
            objValueOf = "null";
        } else {
            objValueOf = Integer.valueOf(c1779610wIm.LIZ);
        }
        sb.append(objValueOf);
        sb.append(" ]");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1779580wIj)) {
            return false;
        }
        C1779580wIj c1779580wIj = (C1779580wIj) obj;
        if (!Objects.equals(this.LIZ, c1779580wIj.LIZ) || !Objects.equals(this.LIZIZ, c1779580wIj.LIZIZ) || !Objects.equals(this.LIZJ, c1779580wIj.LIZJ)) {
            return false;
        }
        return true;
    }

    public C1779580wIj(C1779600wIl c1779600wIl, C1779600wIl c1779600wIl2, C1779610wIm c1779610wIm) {
        this.LIZ = c1779600wIl;
        this.LIZIZ = c1779600wIl2;
        this.LIZJ = c1779610wIm;
    }
}
