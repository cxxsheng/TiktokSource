package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FiZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2318601FiZ {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public Long LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;

    public C2318601FiZ() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2318601FiZ)) {
            return false;
        }
        C2318601FiZ c2318601FiZ = (C2318601FiZ) obj;
        return Intrinsics.areEqual(this.LIZ, c2318601FiZ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2318601FiZ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2318601FiZ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2318601FiZ.LIZLLL) && Intrinsics.areEqual(this.LJ, c2318601FiZ.LJ) && Intrinsics.areEqual(this.LJFF, c2318601FiZ.LJFF) && Intrinsics.areEqual(this.LJI, c2318601FiZ.LJI) && Intrinsics.areEqual(this.LJII, c2318601FiZ.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJII;
        return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cur play gid:");
        sb.append(this.LIZ);
        sb.append(", cur play name:");
        sb.append(this.LIZIZ);
        sb.append(", cur play author id:");
        sb.append(this.LIZJ);
        sb.append(", cur play author id:");
        sb.append(this.LIZJ);
        sb.append(", cur play music id:");
        sb.append(this.LIZLLL);
        sb.append(", cur play hashtags:");
        sb.append(this.LJ);
        sb.append(", cur play prop ids:");
        sb.append(this.LJFF);
        sb.append(", pre play gid:");
        sb.append(this.LJI);
        sb.append(", pre play name:");
        sb.append(this.LJII);
        return StringBuilderCache.release(sb);
    }

    public C2318601FiZ(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
    }
}
