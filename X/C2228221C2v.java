package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1C2v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2228221C2v {
    public final String LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Map<String, String> LJ;
    public final String LJFF;
    public final byte[] LJI;
    public final boolean LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2228221C2v)) {
            return false;
        }
        C2228221C2v c2228221C2v = (C2228221C2v) obj;
        return Intrinsics.areEqual(this.LIZ, c2228221C2v.LIZ) && this.LIZIZ == c2228221C2v.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2228221C2v.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2228221C2v.LIZLLL) && Intrinsics.areEqual(this.LJ, c2228221C2v.LJ) && Intrinsics.areEqual(this.LJFF, c2228221C2v.LJFF) && Intrinsics.areEqual(this.LJI, c2228221C2v.LJI) && this.LJII == c2228221C2v.LJII;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        boolean z = this.LIZIZ;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iHashCode + i) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (i2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Map<String, String> map = this.LJ;
        int iHashCode4 = (iHashCode3 + (map != null ? map.hashCode() : 0)) * 31;
        String str4 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        byte[] bArr = this.LJI;
        return ((iHashCode5 + (bArr != null ? Arrays.hashCode(bArr) : 0)) * 31) + (this.LJII ? 1 : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HttpParamsTemp(url=");
        sb.append(this.LIZ);
        sb.append(", usePrefetchCache=");
        sb.append(this.LIZIZ);
        sb.append(", method=");
        sb.append(this.LIZJ);
        sb.append(", data=");
        sb.append(this.LIZLLL);
        sb.append(", headers=");
        sb.append(this.LJ);
        sb.append(", responseType=");
        sb.append(this.LJFF);
        sb.append(", buffer0=");
        sb.append(Arrays.toString(this.LJI));
        sb.append(", withCommonParams=");
        sb.append(this.LJII);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public C2228221C2v(String str, boolean z, String str2, String str3, Map<String, String> map, String str4, byte[] bArr, boolean z2) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = map;
        this.LJFF = str4;
        this.LJI = bArr;
        this.LJII = z2;
    }
}
