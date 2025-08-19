package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vMz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1743780vMz {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final Bundle LJFF;
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1743780vMz)) {
            return false;
        }
        C1743780vMz c1743780vMz = (C1743780vMz) obj;
        return Intrinsics.areEqual(this.LIZ, c1743780vMz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1743780vMz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1743780vMz.LIZJ) && this.LIZLLL == c1743780vMz.LIZLLL && Intrinsics.areEqual(this.LJ, c1743780vMz.LJ) && Intrinsics.areEqual(this.LJFF, c1743780vMz.LJFF) && Intrinsics.areEqual(this.LJI, c1743780vMz.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        String str4 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Bundle bundle = this.LJFF;
        int iHashCode5 = (iHashCode4 + (bundle == null ? 0 : bundle.hashCode())) * 31;
        String str5 = this.LJI;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterProfilePageParam(userId=");
        sb.append(this.LIZ);
        sb.append(", userSecUid=");
        sb.append(this.LIZIZ);
        sb.append(", conId=");
        sb.append(this.LIZJ);
        sb.append(", userFromStranger=");
        sb.append(this.LIZLLL);
        sb.append(", scene=");
        sb.append(this.LJ);
        sb.append(", ext=");
        sb.append(this.LJFF);
        sb.append(", enterFrom=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1743780vMz(String str, String str2, String str3, Bundle bundle, String str4, int i) {
        str3 = (i & 16) != 0 ? null : str3;
        bundle = (i & 32) != 0 ? null : bundle;
        str4 = (i & 64) != 0 ? null : str4;
        this.LIZ = str;
        this.LIZIZ = null;
        this.LIZJ = str2;
        this.LIZLLL = false;
        this.LJ = str3;
        this.LJFF = bundle;
        this.LJI = str4;
    }
}
