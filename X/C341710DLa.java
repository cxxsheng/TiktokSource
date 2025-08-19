package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DLa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C341710DLa {
    public final String LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final ECUrlModel LJ;
    public final String LJFF;
    public final String LJI;
    public final Map<String, String> LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C341710DLa)) {
            return false;
        }
        C341710DLa c341710DLa = (C341710DLa) obj;
        return Intrinsics.areEqual(this.LIZ, c341710DLa.LIZ) && this.LIZIZ == c341710DLa.LIZIZ && this.LIZJ == c341710DLa.LIZJ && Intrinsics.areEqual(this.LIZLLL, c341710DLa.LIZLLL) && Intrinsics.areEqual(this.LJ, c341710DLa.LJ) && Intrinsics.areEqual(this.LJFF, c341710DLa.LJFF) && Intrinsics.areEqual(this.LJI, c341710DLa.LJI) && Intrinsics.areEqual(this.LJII, c341710DLa.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c341710DLa.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c341710DLa.LJIIIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.LJ;
        int iHashCode3 = (iHashCode2 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Map<String, String> map = this.LJII;
        int iHashCode6 = (iHashCode5 + (map == null ? 0 : map.hashCode())) * 31;
        String str4 = this.LJIIIIZZ;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIZ;
        return iHashCode7 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BenefitBannerData(availableAmount=");
        sb.append(this.LIZ);
        sb.append(", earliestAvailableExpiredTime=");
        sb.append(this.LIZIZ);
        sb.append(", serverTime=");
        sb.append(this.LIZJ);
        sb.append(", toastTip=");
        sb.append(this.LIZLLL);
        sb.append(", toastIcon=");
        sb.append(this.LJ);
        sb.append(", benefitType=");
        sb.append(this.LJFF);
        sb.append(", text=");
        sb.append(this.LJI);
        sb.append(", trackParams=");
        sb.append(this.LJII);
        sb.append(", clickSchema=");
        sb.append(this.LJIIIIZZ);
        sb.append(", halfScreenSchema=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C341710DLa(String availableAmount, long j, long j2, String str, ECUrlModel eCUrlModel, String str2, String str3, Map<String, String> map, String str4, String str5) {
        Intrinsics.checkNotNullParameter(availableAmount, "availableAmount");
        this.LIZ = availableAmount;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = str;
        this.LJ = eCUrlModel;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = map;
        this.LJIIIIZZ = str4;
        this.LJIIIZ = str5;
    }
}
