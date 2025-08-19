package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import java.io.UnsupportedEncodingException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uyp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C794160Uyp implements C01H9 {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final int LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final String LJIILL;
    public final String LJIILLIIL;
    public final String LJIIZILJ;
    public final String LJIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C794160Uyp)) {
            return false;
        }
        C794160Uyp c794160Uyp = (C794160Uyp) obj;
        return Intrinsics.areEqual(this.LIZ, c794160Uyp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c794160Uyp.LIZIZ) && this.LIZJ == c794160Uyp.LIZJ && this.LIZLLL == c794160Uyp.LIZLLL && Intrinsics.areEqual(this.LJ, c794160Uyp.LJ) && this.LJFF == c794160Uyp.LJFF && this.LJI == c794160Uyp.LJI && Intrinsics.areEqual(this.LJII, c794160Uyp.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c794160Uyp.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c794160Uyp.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c794160Uyp.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c794160Uyp.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c794160Uyp.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c794160Uyp.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c794160Uyp.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c794160Uyp.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c794160Uyp.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c794160Uyp.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c794160Uyp.LJIJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        String str2 = this.LJ;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LJFF) * 31) + this.LJI) * 31;
        String str3 = this.LJII;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIIIZZ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIZ;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIJ;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIJJI;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIL;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIILIIL;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIILJJIL;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.LJIILL;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.LJIILLIIL;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.LJIIZILJ;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.LJIJ;
        return iHashCode14 + (str14 != null ? str14.hashCode() : 0);
    }

    public final String toString() {
        return O.C("SendSmsCodeParams(mobile=", this.LIZ, ", captcha=", this.LIZIZ, ", type=", Integer.valueOf(this.LIZJ), ", unbindExist=", Integer.valueOf(this.LIZLLL), ", ticket=", this.LJ, ", checkRegister=", Integer.valueOf(this.LJFF), ", autoRead=", Integer.valueOf(this.LJI), ", sharkTicket=", this.LJII, ", unusableMobileTicket=", this.LJIIIIZZ, ", oldMobile=", this.LJIIIZ, ", needConfirmRiskScene=", this.LJIIJ, ", confirmRisk=", this.LJIIJJI, ", notLoginTicket=", this.LJIIL, ", verifyTicket=", this.LJIILIIL, ", secUid=", this.LJIILJJIL, ", shareLoginToken=", this.LJIILL, ", clientPackage=", this.LJIILLIIL, ", clientSignature=", this.LJIIZILJ, ", tokenVerifier=", this.LJIJ, ')');
    }

    @Override // X.C01H9
    public final Map<String, String> toMap() throws UnsupportedEncodingException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("mobile", this.LIZ);
        String str = this.LJIIIZ;
        if (str != null) {
            linkedHashMap.put("old_mobile", str);
        }
        String str2 = this.LIZIZ;
        if (str2 != null) {
            linkedHashMap.put("captcha", str2);
        }
        String strEncryptWithXor = StringUtils.encryptWithXor(String.valueOf(this.LIZJ));
        Intrinsics.checkNotNullExpressionValue(strEncryptWithXor, "encryptWithXor(...)");
        linkedHashMap.put("type", strEncryptWithXor);
        String strEncryptWithXor2 = StringUtils.encryptWithXor(String.valueOf(this.LIZLLL));
        Intrinsics.checkNotNullExpressionValue(strEncryptWithXor2, "encryptWithXor(...)");
        linkedHashMap.put("unbind_exist", strEncryptWithXor2);
        linkedHashMap.put("mix_mode", ProfileManager.VERSION);
        int i = this.LJFF;
        if (i == 1) {
            linkedHashMap.put("check_register", ProfileManager.VERSION);
        } else if (i == 0) {
            linkedHashMap.put("check_register", "0");
        }
        String str3 = this.LJ;
        if (str3 != null) {
            linkedHashMap.put("ticket", str3);
        }
        linkedHashMap.put("auto_read", String.valueOf(this.LJI));
        String str4 = this.LJII;
        if (str4 != null) {
            linkedHashMap.put("shark_ticket", str4);
        }
        String str5 = this.LJIIIIZZ;
        if (str5 != null) {
            linkedHashMap.put("unusable_mobile_ticket", str5);
        }
        String str6 = this.LJIIJ;
        if (str6 != null) {
            linkedHashMap.put("need_confirm_risk_scene", str6);
        }
        String str7 = this.LJIIJJI;
        if (str7 != null) {
            linkedHashMap.put("confirm_risk", str7);
        }
        String str8 = this.LJIIL;
        if (str8 != null) {
            linkedHashMap.put("not_login_ticket", str8);
        }
        String str9 = this.LJIILIIL;
        if (str9 != null) {
            linkedHashMap.put("verify_ticket", str9);
        }
        String str10 = this.LJIILJJIL;
        if (str10 != null) {
            linkedHashMap.put("sec_user_id", str10);
        }
        String str11 = this.LJIILL;
        if (str11 != null) {
            linkedHashMap.put("share_login_token", str11);
        }
        String str12 = this.LJIILLIIL;
        if (str12 != null) {
            linkedHashMap.put("client_package", str12);
        }
        String str13 = this.LJIIZILJ;
        if (str13 != null) {
            linkedHashMap.put("client_signature", str13);
        }
        String str14 = this.LJIJ;
        if (str14 != null) {
            linkedHashMap.put("token_verifier", str14);
        }
        return linkedHashMap;
    }

    public C794160Uyp(String mobile, int i, String str, int i2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, int i3) {
        String str14 = str7;
        String str15 = str6;
        String str16 = str10;
        String str17 = str9;
        String str18 = str8;
        String str19 = str12;
        String str20 = str11;
        String str21 = (i3 & 1024) != 0 ? null : str5;
        str15 = (i3 & 2048) != 0 ? null : str15;
        str14 = (i3 & 4096) != 0 ? null : str14;
        str18 = (i3 & 8192) != 0 ? null : str18;
        str17 = (i3 & 16384) != 0 ? null : str17;
        str16 = (32768 & i3) != 0 ? null : str16;
        str20 = (65536 & i3) != 0 ? null : str20;
        str19 = (131072 & i3) != 0 ? null : str19;
        String str22 = (i3 & 262144) == 0 ? str13 : null;
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        this.LIZ = mobile;
        this.LIZIZ = "";
        this.LIZJ = i;
        this.LIZLLL = 0;
        this.LJ = str;
        this.LJFF = i2;
        this.LJI = 0;
        this.LJII = str2;
        this.LJIIIIZZ = str3;
        this.LJIIIZ = str4;
        this.LJIIJ = str21;
        this.LJIIJJI = str15;
        this.LJIIL = str14;
        this.LJIILIIL = str18;
        this.LJIILJJIL = str17;
        this.LJIILL = str16;
        this.LJIILLIIL = str20;
        this.LJIIZILJ = str19;
        this.LJIJ = str22;
    }
}
