package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0IxL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C487480IxL {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final JSONObject LJ;
    public final boolean LJFF;
    public final Boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C487480IxL)) {
            return false;
        }
        C487480IxL c487480IxL = (C487480IxL) obj;
        return Intrinsics.areEqual(this.LIZ, c487480IxL.LIZ) && Intrinsics.areEqual(this.LIZIZ, c487480IxL.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c487480IxL.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c487480IxL.LIZLLL) && Intrinsics.areEqual(this.LJ, c487480IxL.LJ) && this.LJFF == c487480IxL.LJFF && Intrinsics.areEqual(this.LJI, c487480IxL.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        JSONObject jSONObject = this.LJ;
        int iHashCode4 = (((iHashCode3 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        Boolean bool = this.LJI;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EncryptedPhoneNumberInfo(iv=");
        sb.append(this.LIZ);
        sb.append(", encryptedData=");
        sb.append(this.LIZIZ);
        sb.append(", cloudId=");
        sb.append(this.LIZJ);
        sb.append(", safeCode=");
        sb.append(this.LIZLLL);
        sb.append(", clue=");
        sb.append(this.LJ);
        sb.append(", eventParamIsDouyinBind=");
        sb.append(this.LJFF);
        sb.append(", needSecondConfirm=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C487480IxL(String iv, String encryptedData, String str, String str2, JSONObject jSONObject, boolean z, Boolean bool) {
        Intrinsics.checkNotNullParameter(iv, "iv");
        Intrinsics.checkNotNullParameter(encryptedData, "encryptedData");
        this.LIZ = iv;
        this.LIZIZ = encryptedData;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = jSONObject;
        this.LJFF = z;
        this.LJI = bool;
    }
}
