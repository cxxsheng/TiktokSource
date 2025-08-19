package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18uO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21475718uO {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final long LJFF;

    public C21475718uO() {
        this(0L, null, null, false, null, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21475718uO)) {
            return false;
        }
        C21475718uO c21475718uO = (C21475718uO) obj;
        return Intrinsics.areEqual(this.LIZ, c21475718uO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21475718uO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21475718uO.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21475718uO.LIZLLL) && this.LJ == c21475718uO.LJ && this.LJFF == c21475718uO.LJFF;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        boolean z = this.LJ;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        long j = this.LJFF;
        return ((iHashCode4 + i) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdVideoPreloadEntity(videoId=");
        sb.append(this.LIZ);
        sb.append(", videoModel=");
        sb.append(this.LIZIZ);
        sb.append(", videoUrl=");
        sb.append(this.LIZJ);
        sb.append(", videoResolution=");
        sb.append(this.LIZLLL);
        sb.append(", enableH265=");
        sb.append(this.LJ);
        sb.append(", videoPreloadSize=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21475718uO(long j, String str, String str2, boolean z, String str3, int i) {
        str = (i & 1) != 0 ? null : str;
        str2 = (i & 2) != 0 ? null : str2;
        str3 = (i & 8) != 0 ? "720p" : str3;
        z = (i & 16) != 0 ? false : z;
        j = (i & 32) != 0 ? 1024L : j;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = null;
        this.LIZLLL = str3;
        this.LJ = z;
        this.LJFF = j;
    }
}
