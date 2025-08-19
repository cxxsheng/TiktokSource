package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fhP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1141400fhP {
    public final Integer LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final HashMap<String, String> LJFF;

    public C1141400fhP() {
        this(null, null, null, null, null, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1141400fhP)) {
            return false;
        }
        C1141400fhP c1141400fhP = (C1141400fhP) obj;
        return Intrinsics.areEqual(this.LIZ, c1141400fhP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1141400fhP.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1141400fhP.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1141400fhP.LIZLLL) && Intrinsics.areEqual(this.LJ, c1141400fhP.LJ) && Intrinsics.areEqual(this.LJFF, c1141400fhP.LJFF);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        HashMap<String, String> map = this.LJFF;
        return iHashCode5 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareCommandParams(schemaType=");
        sb.append(this.LIZ);
        sb.append(", objectId=");
        sb.append(this.LIZIZ);
        sb.append(", shareScene=");
        sb.append(this.LIZJ);
        sb.append(", extraParams=");
        sb.append(this.LIZLLL);
        sb.append(", activityInfo=");
        sb.append(this.LJ);
        sb.append(", activityInfoMap=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1141400fhP(Integer num, String str, String str2, String str3, HashMap map, int i) {
        num = (i & 1) != 0 ? null : num;
        str = (i & 2) != 0 ? null : str;
        str2 = (i & 4) != 0 ? null : str2;
        str3 = (i & 8) != 0 ? null : str3;
        map = (i & 32) != 0 ? null : map;
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = null;
        this.LJFF = map;
    }
}
