package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aCU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C930030aCU {
    public String LIZ;
    public int LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public int LJ;
    public String LJFF;
    public int LJI;
    public String LJII;

    public C930030aCU() {
        this(false, false, 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C930030aCU)) {
            return false;
        }
        C930030aCU c930030aCU = (C930030aCU) obj;
        return Intrinsics.areEqual(this.LIZ, c930030aCU.LIZ) && this.LIZIZ == c930030aCU.LIZIZ && this.LIZJ == c930030aCU.LIZJ && this.LIZLLL == c930030aCU.LIZLLL && this.LJ == c930030aCU.LJ && Intrinsics.areEqual(this.LJFF, c930030aCU.LJFF) && this.LJI == c930030aCU.LJI && Intrinsics.areEqual(this.LJII, c930030aCU.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ) * 31;
        String str2 = this.LJFF;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LJI) * 31;
        String str3 = this.LJII;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CacheStoreStatusInfo(schema=");
        sb.append(this.LIZ);
        sb.append(", updateStatus=");
        sb.append(this.LIZIZ);
        sb.append(", isAddressEmpty=");
        sb.append(this.LIZJ);
        sb.append(", isStoreIdEmpty=");
        sb.append(this.LIZLLL);
        sb.append(", setAddressCode=");
        sb.append(this.LJ);
        sb.append(", setAddressErrorMsg=");
        sb.append(this.LJFF);
        sb.append(", requestErrorCode=");
        sb.append(this.LJI);
        sb.append(", requestErrorMsg=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C930030aCU(boolean z, boolean z2, int i) {
        int i2;
        int i3;
        String str;
        if ((i & 2) != 0) {
            i2 = -1;
        } else {
            i2 = 0;
        }
        z = (i & 4) != 0 ? true : z;
        z2 = (i & 8) != 0 ? true : z2;
        if ((i & 16) != 0) {
            i3 = -1;
        } else {
            i3 = 0;
        }
        if ((i & 32) != 0) {
            str = "";
        } else {
            str = null;
        }
        int i4 = (i & 64) != 0 ? -1 : 0;
        String str2 = (i & 128) == 0 ? null : "";
        this.LIZ = null;
        this.LIZIZ = i2;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = i3;
        this.LJFF = str;
        this.LJI = i4;
        this.LJII = str2;
    }
}
