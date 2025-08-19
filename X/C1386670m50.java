package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m50, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1386670m50 {
    public final String LIZ;
    public long LIZIZ;
    public long LIZJ;
    public final String LIZLLL;
    public String LJ;
    public final String LJFF;

    public C1386670m50() {
        this(null, 0L, 0L, null, null, null, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1386670m50)) {
            return false;
        }
        C1386670m50 c1386670m50 = (C1386670m50) obj;
        return Intrinsics.areEqual(this.LIZ, c1386670m50.LIZ) && this.LIZIZ == c1386670m50.LIZIZ && this.LIZJ == c1386670m50.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1386670m50.LIZLLL) && Intrinsics.areEqual(this.LJ, c1386670m50.LJ) && Intrinsics.areEqual(this.LJFF, c1386670m50.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (i2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoDownloadResultDTO(videoFilePath=");
        sb.append(this.LIZ);
        sb.append(", videoCacheSize=");
        sb.append(this.LIZIZ);
        sb.append(", videoTotalSize=");
        sb.append(this.LIZJ);
        sb.append(", videoDownloadUrl=");
        sb.append(this.LIZLLL);
        sb.append(", editPagePlayUrl=");
        sb.append(this.LJ);
        sb.append(", apiDownloadUrl=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1386670m50(String str, long j, long j2, String str2, String str3, String str4, int i) {
        str = (i & 1) != 0 ? null : str;
        j = (i & 2) != 0 ? 0L : j;
        j2 = (i & 4) != 0 ? 0L : j2;
        str2 = (i & 8) != 0 ? "" : str2;
        str3 = (i & 16) != 0 ? "" : str3;
        str4 = (i & 32) != 0 ? "" : str4;
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
    }
}
