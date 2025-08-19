package X;

import com.bytedance.common.profilesdk.ProfileManager;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0V1l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C795260V1l implements C01H9 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Long LJ;
    public final String LJFF;
    public final String LJI;
    public final Integer LJII;
    public final String LJIIIIZZ;
    public final Boolean LJIIIZ;
    public final String LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;
    public final Boolean LJIILIIL;
    public final Boolean LJIILJJIL;

    @Override // X.C01H9
    public final Map<String, String> toMap() {
        Object obj;
        Object obj2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = this.LIZ;
        if (str != null && str.length() != 0) {
            linkedHashMap.put("platform", this.LIZ);
        }
        String str2 = this.LIZIZ;
        if (str2 != null && str2.length() != 0) {
            linkedHashMap.put("access_token", this.LIZIZ);
        }
        Long l = this.LJ;
        if (l != null) {
            linkedHashMap.put("expires_in", l.toString());
        }
        String str3 = this.LJFF;
        if (str3 != null && str3.length() != 0) {
            linkedHashMap.put("platform_app_id", this.LJFF);
        }
        String str4 = this.LJI;
        if (str4 != null && str4.length() != 0) {
            linkedHashMap.put("uid", this.LJI);
        }
        Integer num = this.LJII;
        if (num != null) {
            linkedHashMap.put("verify_type", num.toString());
        }
        String str5 = this.LJIIIIZZ;
        if (str5 != null && str5.length() != 0) {
            linkedHashMap.put("verified_ticket", this.LJIIIIZZ);
        }
        Boolean bool = this.LJIIIZ;
        String str6 = ProfileManager.VERSION;
        if (bool != null) {
            if (!bool.booleanValue()) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            linkedHashMap.put("multi_login", obj2);
        }
        String str7 = this.LJIIJ;
        if (str7 != null && str7.length() != 0) {
            linkedHashMap.put("profile_key", this.LJIIJ);
        }
        String str8 = this.LIZJ;
        if (str8 != null && str8.length() != 0) {
            linkedHashMap.put("access_token_secret", this.LIZJ);
        }
        String str9 = this.LIZLLL;
        if (str9 != null && str9.length() != 0) {
            linkedHashMap.put("code", this.LIZLLL);
        }
        if (!this.LJIIJJI) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("multi_login", obj);
        if (!this.LJIIL) {
            str6 = "0";
        }
        linkedHashMap.put("user_api_need_combine", str6);
        Boolean bool2 = this.LJIILIIL;
        if (bool2 != null) {
            linkedHashMap.put("check_bind", bool2.toString());
        }
        Boolean bool3 = this.LJIILJJIL;
        if (bool3 != null) {
            linkedHashMap.put("login_only", bool3.toString());
        }
        return linkedHashMap;
    }

    public C795260V1l(String str, String str2, String str3, String str4, Long l, String str5, String str6, Integer num, String str7, Boolean bool, String str8, boolean z, boolean z2, Boolean bool2, Boolean bool3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = l;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = num;
        this.LJIIIIZZ = str7;
        this.LJIIIZ = bool;
        this.LJIIJ = str8;
        this.LJIIJJI = z;
        this.LJIIL = z2;
        this.LJIILIIL = bool2;
        this.LJIILJJIL = bool3;
    }
}
