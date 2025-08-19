package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ROY, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0ROY {
    public final String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0ROY)) {
            return false;
        }
        C0ROY c0roy = (C0ROY) obj;
        return Intrinsics.areEqual(this.LIZ, c0roy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0roy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0roy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0roy.LIZLLL) && Intrinsics.areEqual(this.LJ, c0roy.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiyPropDataModel(diyType=");
        sb.append(this.LIZ);
        sb.append(", templatePropId=");
        sb.append(this.LIZIZ);
        sb.append(", customizedPropId=");
        sb.append(this.LIZJ);
        sb.append(", requestCustomizedPropId=");
        sb.append(this.LIZLLL);
        sb.append(", requestCustomizedDir=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0ROY(String diyType, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(diyType, "diyType");
        this.LIZ = diyType;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
    }
}
