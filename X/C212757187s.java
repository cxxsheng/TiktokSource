package X;

import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;

/* renamed from: X.187s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212757187s {
    public final long LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final long LJFF;

    public final int hashCode() {
        return Objects.hashCode(Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Long.valueOf(this.LJFF));
    }

    public final String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("hitCount", this.LIZ);
        stringHelper.add("missCount", this.LIZIZ);
        stringHelper.add("loadSuccessCount", this.LIZJ);
        stringHelper.add("loadExceptionCount", this.LIZLLL);
        stringHelper.add("totalLoadTime", this.LJ);
        stringHelper.add("evictionCount", this.LJFF);
        return stringHelper.toString();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C212757187s)) {
            return false;
        }
        C212757187s c212757187s = (C212757187s) obj;
        if (this.LIZ != c212757187s.LIZ || this.LIZIZ != c212757187s.LIZIZ || this.LIZJ != c212757187s.LIZJ || this.LIZLLL != c212757187s.LIZLLL || this.LJ != c212757187s.LJ || this.LJFF != c212757187s.LJFF) {
            return false;
        }
        return true;
    }

    public C212757187s(long j, long j2, long j3, long j4, long j5, long j6) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        if (j >= 0) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z);
        if (j2 >= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        Preconditions.checkArgument(z2);
        if (j3 >= 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        Preconditions.checkArgument(z3);
        if (j4 >= 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        Preconditions.checkArgument(z4);
        if (j5 >= 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        Preconditions.checkArgument(z5);
        Preconditions.checkArgument(j6 >= 0);
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = j4;
        this.LJ = j5;
        this.LJFF = j6;
    }
}
