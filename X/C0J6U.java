package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0J6U, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J6U {
    public final JSONObject LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0J6U)) {
            return false;
        }
        C0J6U c0j6u = (C0J6U) obj;
        return Intrinsics.areEqual(this.LIZ, c0j6u.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0j6u.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0j6u.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0j6u.LIZLLL) && Intrinsics.areEqual(this.LJ, c0j6u.LJ) && Intrinsics.areEqual(this.LJFF, c0j6u.LJFF) && Intrinsics.areEqual(this.LJI, c0j6u.LJI) && Intrinsics.areEqual(this.LJII, c0j6u.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJI;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJII;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ServerUserInfo(userInfo=");
        sb.append(this.LIZ);
        sb.append(", rawData=");
        sb.append(this.LIZIZ);
        sb.append(", encryptedData=");
        sb.append(this.LIZJ);
        sb.append(", iv=");
        sb.append(this.LIZLLL);
        sb.append(", signature=");
        sb.append(this.LJ);
        sb.append(", cloudId=");
        sb.append(this.LJFF);
        sb.append(", phoneNumber=");
        sb.append(this.LJI);
        sb.append(", did=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0J6U(String rawData, String str, String str2, String str3, String str4, String str5, JSONObject userInfo, int i) {
        str = (i & 4) != 0 ? null : str;
        str2 = (i & 8) != 0 ? null : str2;
        str3 = (i & 16) != 0 ? null : str3;
        str4 = (i & 32) != 0 ? null : str4;
        str5 = (i & 64) != 0 ? null : str5;
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        this.LIZ = userInfo;
        this.LIZIZ = rawData;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = null;
    }
}
