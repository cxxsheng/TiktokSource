package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Hd0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366111Hd0 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2366111Hd0)) {
            return false;
        }
        C2366111Hd0 c2366111Hd0 = (C2366111Hd0) obj;
        return Intrinsics.areEqual(this.LIZ, c2366111Hd0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2366111Hd0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2366111Hd0.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2366111Hd0.LIZLLL) && Intrinsics.areEqual(this.LJ, c2366111Hd0.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FpsCommonParam(isFirstRoom=");
        sb.append(this.LIZ);
        sb.append(", hasPreload=");
        sb.append(this.LIZIZ);
        sb.append(", deviceRate=");
        sb.append(this.LIZJ);
        sb.append(", liveModel=");
        sb.append(this.LIZLLL);
        sb.append(", scene=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2366111Hd0(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
