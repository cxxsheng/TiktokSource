package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Lz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20293614Lz {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20293614Lz)) {
            return false;
        }
        C20293614Lz c20293614Lz = (C20293614Lz) obj;
        return Intrinsics.areEqual(this.LIZ, c20293614Lz.LIZ) && this.LIZIZ == c20293614Lz.LIZIZ && Intrinsics.areEqual(this.LIZJ, c20293614Lz.LIZJ) && this.LIZLLL == c20293614Lz.LIZLLL && Intrinsics.areEqual(this.LJ, c20293614Lz.LJ) && Intrinsics.areEqual(this.LJFF, c20293614Lz.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        long j = this.LIZLLL;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str3 = this.LJ;
        int iHashCode3 = (i + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InnerBackParam(groupId=");
        sb.append(this.LIZ);
        sb.append(", awemeType=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(", duration=");
        sb.append(this.LIZLLL);
        sb.append(", enterMethod=");
        sb.append(this.LJ);
        sb.append(", preEnterMethod=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20293614Lz() {
        this(-1, "", 0L, "", "", "");
    }

    public C20293614Lz(int i, String str, long j, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = str2;
        this.LIZLLL = j;
        this.LJ = str3;
        this.LJFF = str4;
    }
}
