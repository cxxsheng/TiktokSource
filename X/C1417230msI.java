package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0msI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1417230msI {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final JSONObject LIZLLL;
    public final C1417210msG LJ;
    public final String LJFF;
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1417230msI)) {
            return false;
        }
        C1417230msI c1417230msI = (C1417230msI) obj;
        return this.LIZ == c1417230msI.LIZ && Intrinsics.areEqual(this.LIZIZ, c1417230msI.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1417230msI.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1417230msI.LIZLLL) && Intrinsics.areEqual(this.LJ, c1417230msI.LJ) && Intrinsics.areEqual(this.LJFF, c1417230msI.LJFF) && Intrinsics.areEqual(this.LJI, c1417230msI.LJI);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        JSONObject jSONObject = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        C1417210msG c1417210msG = this.LJ;
        int iHashCode4 = (iHashCode3 + (c1417210msG == null ? 0 : c1417210msG.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveCertVerifyEvent(errorCode=");
        sb.append(this.LIZ);
        sb.append(", errorMsg=");
        sb.append(this.LIZIZ);
        sb.append(", ticket=");
        sb.append(this.LIZJ);
        sb.append(", extraData=");
        sb.append(this.LIZLLL);
        sb.append(", status=");
        sb.append(this.LJ);
        sb.append(", scene=");
        sb.append(this.LJFF);
        sb.append(", uniqueId=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1417230msI(int i, String str, String str2, JSONObject jSONObject, C1417210msG c1417210msG, String str3, String str4) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = jSONObject;
        this.LJ = c1417210msG;
        this.LJFF = str3;
        this.LJI = str4;
    }
}
