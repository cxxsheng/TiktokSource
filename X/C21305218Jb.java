package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Jb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21305218Jb {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21305218Jb)) {
            return false;
        }
        C21305218Jb c21305218Jb = (C21305218Jb) obj;
        return this.LIZ == c21305218Jb.LIZ && Intrinsics.areEqual(this.LIZIZ, c21305218Jb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21305218Jb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21305218Jb.LIZLLL) && Intrinsics.areEqual(this.LJ, c21305218Jb.LJ) && this.LJFF == c21305218Jb.LJFF && Intrinsics.areEqual(this.LJI, c21305218Jb.LJI);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJFF) * 31;
        String str5 = this.LJI;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Calendar(id=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", displayName=");
        sb.append(this.LIZJ);
        sb.append(", accountType=");
        sb.append(this.LIZLLL);
        sb.append(", accountName=");
        sb.append(this.LJ);
        sb.append(", visible=");
        sb.append(this.LJFF);
        sb.append(", ownerAccount=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21305218Jb() {
        this(0L, null, 0, null, null, null, null);
    }

    public C21305218Jb(long j, String str, int i, String str2, String str3, String str4, String str5) {
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = i;
        this.LJI = str5;
    }
}
