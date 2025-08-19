package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import java.io.UnsupportedEncodingException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UZk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778610UZk implements C01H9 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Integer LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final Integer LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C778610UZk)) {
            return false;
        }
        C778610UZk c778610UZk = (C778610UZk) obj;
        return Intrinsics.areEqual(this.LIZ, c778610UZk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c778610UZk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c778610UZk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c778610UZk.LIZLLL) && Intrinsics.areEqual(this.LJ, c778610UZk.LJ) && this.LJFF == c778610UZk.LJFF && this.LJI == c778610UZk.LJI && Intrinsics.areEqual(this.LJII, c778610UZk.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c778610UZk.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c778610UZk.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c778610UZk.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c778610UZk.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c778610UZk.LJIIL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode4 = (((((iHashCode3 + (num == null ? 0 : num.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        Integer num2 = this.LJII;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.LJIIIIZZ;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIIZ;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIJ;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIJJI;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIL;
        return iHashCode9 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        return "SmsLoginParams(mobile=" + this.LIZ + ", code=" + this.LIZIZ + ", smsCodeKey=" + this.LIZJ + ", captcha=" + this.LIZLLL + ", authOpposite=" + this.LJ + ", needVcd=" + this.LJFF + ", needLiteUser=" + this.LJI + ", scenario=" + this.LJII + ", secUid=" + this.LJIIIIZZ + ", shareLoginToken=" + this.LJIIIZ + ", clientPackage=" + this.LJIIJ + ", clientSignature=" + this.LJIIJJI + ", tokenVerifier=" + this.LJIIL + ')';
    }

    @Override // X.C01H9
    public final Map<String, String> toMap() throws UnsupportedEncodingException {
        boolean z;
        Object obj;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strEncryptWithXor = StringUtils.encryptWithXor(this.LIZ);
        if (strEncryptWithXor == null) {
            strEncryptWithXor = "";
        }
        linkedHashMap.put("mobile", strEncryptWithXor);
        String str = this.LIZLLL;
        if (str != null) {
            linkedHashMap.put("captcha", str);
        }
        if (this.LIZIZ.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            String strEncryptWithXor2 = StringUtils.encryptWithXor(this.LIZIZ);
            Intrinsics.checkNotNullExpressionValue(strEncryptWithXor2, "encryptWithXor(...)");
            linkedHashMap.put("code", strEncryptWithXor2);
        }
        String str2 = this.LIZJ;
        if (str2 != null) {
            String strEncryptWithXor3 = StringUtils.encryptWithXor(str2);
            Intrinsics.checkNotNullExpressionValue(strEncryptWithXor3, "encryptWithXor(...)");
            linkedHashMap.put("sms_code_key", strEncryptWithXor3);
        }
        String str3 = ProfileManager.VERSION;
        linkedHashMap.put("mix_mode", ProfileManager.VERSION);
        Integer num = this.LJ;
        if (num != null) {
            linkedHashMap.put("auth_opposite", String.valueOf(num.intValue()));
        }
        if (!this.LJI) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("user_api_need_combine", obj);
        if (!this.LJFF) {
            str3 = "0";
        }
        linkedHashMap.put("is_vcd_multi_account", str3);
        String str4 = this.LJIIIIZZ;
        if (str4 != null) {
            linkedHashMap.put("sec_user_id", str4);
        }
        Integer num2 = this.LJII;
        if (num2 != null) {
            String strEncryptWithXor4 = StringUtils.encryptWithXor(String.valueOf(num2.intValue()));
            Intrinsics.checkNotNullExpressionValue(strEncryptWithXor4, "encryptWithXor(...)");
            linkedHashMap.put("type", strEncryptWithXor4);
        }
        String str5 = this.LJIIIZ;
        if (str5 != null) {
            linkedHashMap.put("share_login_token", str5);
        }
        String str6 = this.LJIIJ;
        if (str6 != null) {
            linkedHashMap.put("client_package", str6);
        }
        String str7 = this.LJIIJJI;
        if (str7 != null) {
            linkedHashMap.put("client_signature", str7);
        }
        String str8 = this.LJIIL;
        if (str8 != null) {
            linkedHashMap.put("token_verifier", str8);
        }
        return linkedHashMap;
    }

    public C778610UZk(String mobile, String code, String str, Integer num, boolean z, Integer num2, String str2, String str3, String str4, String str5, String str6, int i) {
        str = (i & 4) != 0 ? null : str;
        num = (i & 16) != 0 ? null : num;
        z = (i & 32) != 0 ? false : z;
        boolean z2 = (i & 64) == 0;
        num2 = (i & 128) != 0 ? null : num2;
        str2 = (i & 256) != 0 ? null : str2;
        str3 = (i & 512) != 0 ? null : str3;
        str4 = (i & 1024) != 0 ? null : str4;
        str5 = (i & 2048) != 0 ? null : str5;
        str6 = (i & 4096) != 0 ? null : str6;
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        Intrinsics.checkNotNullParameter(code, "code");
        this.LIZ = mobile;
        this.LIZIZ = code;
        this.LIZJ = str;
        this.LIZLLL = null;
        this.LJ = num;
        this.LJFF = z;
        this.LJI = z2;
        this.LJII = num2;
        this.LJIIIIZZ = str2;
        this.LJIIIZ = str3;
        this.LJIIJ = str4;
        this.LJIIJJI = str5;
        this.LJIIL = str6;
    }
}
