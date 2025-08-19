package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.io.UnsupportedEncodingException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UXQ, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UXQ implements C01H9 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final boolean LJI;

    public C0UXQ() {
        this(null, null, null, null, 0, false, null, NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UXQ)) {
            return false;
        }
        C0UXQ c0uxq = (C0UXQ) obj;
        return Intrinsics.areEqual(this.LIZ, c0uxq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0uxq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0uxq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0uxq.LIZLLL) && Intrinsics.areEqual(this.LJ, c0uxq.LJ) && this.LJFF == c0uxq.LJFF && this.LJI == c0uxq.LJI;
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
        return ((((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.LJFF) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ForceBindLoginParams(token=");
        sb.append(this.LIZ);
        sb.append(", from=");
        sb.append(this.LIZIZ);
        sb.append(", profileKey=");
        sb.append(this.LIZJ);
        sb.append(", providerAppId=");
        sb.append(this.LIZLLL);
        sb.append(", verifyTicket=");
        sb.append(this.LJ);
        sb.append(", bindLogicType=");
        sb.append(this.LJFF);
        sb.append(", needLiteUser=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C01H9
    public final Map<String, String> toMap() throws UnsupportedEncodingException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strEncryptWithXor = StringUtils.encryptWithXor(this.LIZ);
        Intrinsics.checkNotNullExpressionValue(strEncryptWithXor, "encryptWithXor(...)");
        linkedHashMap.put("token", strEncryptWithXor);
        String strEncryptWithXor2 = StringUtils.encryptWithXor(this.LIZIZ);
        Intrinsics.checkNotNullExpressionValue(strEncryptWithXor2, "encryptWithXor(...)");
        linkedHashMap.put("from", strEncryptWithXor2);
        String str = this.LIZJ;
        if (str != null && str.length() > 0) {
            linkedHashMap.put("profile_key", str);
        }
        String str2 = ProfileManager.VERSION;
        linkedHashMap.put("bind_logic_type", ProfileManager.VERSION);
        linkedHashMap.put("mix_mode", ProfileManager.VERSION);
        String str3 = this.LIZLLL;
        if (str3 != null) {
            linkedHashMap.put("provider_app_id", str3);
        }
        String str4 = this.LJ;
        if (str4 != null) {
            linkedHashMap.put("verify_ticket", str4);
        }
        linkedHashMap.put("bind_logic_type", String.valueOf(this.LJFF));
        if (!this.LJI) {
            str2 = "0";
        }
        linkedHashMap.put("user_api_need_combine", str2);
        return linkedHashMap;
    }

    public C0UXQ(String str, String str2, String str3, String str4, int i, boolean z, String str5, int i2) {
        str = (i2 & 1) != 0 ? null : str;
        str2 = (i2 & 2) != 0 ? null : str2;
        str3 = (i2 & 4) != 0 ? null : str3;
        str4 = (i2 & 8) != 0 ? null : str4;
        str5 = (i2 & 16) != 0 ? null : str5;
        i = (i2 & 32) != 0 ? 1 : i;
        z = (i2 & 64) != 0 ? false : z;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = i;
        this.LJI = z;
    }
}
