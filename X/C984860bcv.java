package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bcv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C984860bcv {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    public C984860bcv() {
        this(null, null, null, null, null, null, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C984860bcv)) {
            return false;
        }
        C984860bcv c984860bcv = (C984860bcv) obj;
        return Intrinsics.areEqual(this.LIZ, c984860bcv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c984860bcv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c984860bcv.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c984860bcv.LIZLLL) && Intrinsics.areEqual(this.LJ, c984860bcv.LJ) && Intrinsics.areEqual(this.LJFF, c984860bcv.LJFF);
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
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SaasCardParams(cardId=");
        sb.append(this.LIZ);
        sb.append(", cardSubType=");
        sb.append(this.LIZIZ);
        sb.append(", aid=");
        sb.append(this.LIZJ);
        sb.append(", poiId=");
        sb.append(this.LIZLLL);
        sb.append(", productId=");
        sb.append(this.LJ);
        sb.append(", roomId=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C984860bcv(String str, String str2, String str3, String str4, String str5, String str6, int i) {
        str = (i & 1) != 0 ? null : str;
        str2 = (i & 2) != 0 ? null : str2;
        str3 = (i & 4) != 0 ? null : str3;
        str4 = (i & 8) != 0 ? null : str4;
        str5 = (i & 16) != 0 ? null : str5;
        str6 = (i & 32) != 0 ? null : str6;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
    }
}
