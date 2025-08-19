package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TzW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C769110TzW {
    public final String LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final String LJ;
    public boolean LJFF;
    public boolean LJI;
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C769110TzW)) {
            return false;
        }
        C769110TzW c769110TzW = (C769110TzW) obj;
        return Intrinsics.areEqual(this.LIZ, c769110TzW.LIZ) && this.LIZIZ == c769110TzW.LIZIZ && this.LIZJ == c769110TzW.LIZJ && this.LIZLLL == c769110TzW.LIZLLL && Intrinsics.areEqual(this.LJ, c769110TzW.LJ) && this.LJFF == c769110TzW.LJFF && this.LJI == c769110TzW.LJI && Intrinsics.areEqual(this.LJII, c769110TzW.LJII);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LIZLLL;
        int iHashCode2 = (((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.LJ.hashCode()) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        String str = this.LJII;
        return iHashCode2 + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SlotEditItemData(id=");
        sb.append(this.LIZ);
        sb.append(", duration=");
        sb.append(this.LIZIZ);
        sb.append(", startTime=");
        sb.append(this.LIZJ);
        sb.append(", endTime=");
        sb.append(this.LIZLLL);
        sb.append(", cover=");
        sb.append(this.LJ);
        sb.append(", choose=");
        sb.append(this.LJFF);
        sb.append(", playState=");
        sb.append(this.LJI);
        sb.append(", materialId=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C769110TzW(long j, long j2, long j3, String id, String cover, String str, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(cover, "cover");
        this.LIZ = id;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJ = cover;
        this.LJFF = false;
        this.LJI = z;
        this.LJII = str;
    }
}
