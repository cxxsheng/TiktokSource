package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RYG, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RYG {
    public final String LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public String LJ;
    public String[] LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public InterfaceC567700M8f LJIIIZ;

    public C0RYG() {
        this(null, 0L, 0L, null, null, null, false, false, 1023);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0RYG)) {
            return false;
        }
        C0RYG c0ryg = (C0RYG) obj;
        return Intrinsics.areEqual(this.LIZ, c0ryg.LIZ) && this.LIZIZ == c0ryg.LIZIZ && this.LIZJ == c0ryg.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0ryg.LIZLLL) && Intrinsics.areEqual(this.LJ, c0ryg.LJ) && Intrinsics.areEqual(this.LJFF, c0ryg.LJFF) && this.LJI == c0ryg.LJI && this.LJII == c0ryg.LJII && this.LJIIIIZZ == c0ryg.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c0ryg.LJIIIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int iHashCode2 = (((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LIZLLL.hashCode()) * 31;
        String str2 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String[] strArr = this.LJFF;
        int iHashCode4 = (((((((iHashCode3 + (strArr == null ? 0 : Arrays.hashCode(strArr))) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31;
        InterfaceC567700M8f interfaceC567700M8f = this.LJIIIZ;
        return iHashCode4 + (interfaceC567700M8f != null ? interfaceC567700M8f.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaQueryParams(selectAlbumPath=");
        sb.append(this.LIZ);
        sb.append(", startTime=");
        sb.append(this.LIZIZ);
        sb.append(", endTime=");
        sb.append(this.LIZJ);
        sb.append(", order=");
        sb.append(this.LIZLLL);
        sb.append(", selection=");
        sb.append(this.LJ);
        sb.append(", selectionArgs=");
        sb.append(Arrays.toString(this.LJFF));
        sb.append(", deepFetchImgResolution=");
        sb.append(this.LJI);
        sb.append(", isLoadLocationData=");
        sb.append(this.LJII);
        sb.append(", hasGif=");
        sb.append(this.LJIIIIZZ);
        sb.append(", mediaQueryFilter=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0RYG(String str, long j, long j2, String order, String str2, String[] strArr, boolean z, boolean z2, int i) {
        boolean z3;
        str = (i & 1) != 0 ? null : str;
        j = (i & 2) != 0 ? -1L : j;
        j2 = (i & 4) != 0 ? -1L : j2;
        order = (i & 8) != 0 ? "DESC" : order;
        str2 = (i & 16) != 0 ? null : str2;
        strArr = (i & 32) != 0 ? null : strArr;
        if ((i & 64) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        z = (i & 128) != 0 ? false : z;
        z2 = (i & 256) != 0 ? false : z2;
        Intrinsics.checkNotNullParameter(order, "order");
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = order;
        this.LJ = str2;
        this.LJFF = strArr;
        this.LJI = z3;
        this.LJII = z;
        this.LJIIIIZZ = z2;
        this.LJIIIZ = null;
    }
}
