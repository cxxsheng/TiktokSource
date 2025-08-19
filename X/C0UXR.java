package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.UnsupportedEncodingException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UXR, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UXR implements C01H9 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UXR)) {
            return false;
        }
        C0UXR c0uxr = (C0UXR) obj;
        return Intrinsics.areEqual(this.LIZ, c0uxr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0uxr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0uxr.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0uxr.LIZLLL) && this.LJ == c0uxr.LJ && this.LJFF == c0uxr.LJFF && this.LJI == c0uxr.LJI;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        String str3 = this.LIZLLL;
        return ((((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PasswordLoginParams(email=");
        sb.append(this.LIZ);
        sb.append(", mobile=");
        sb.append(this.LIZIZ);
        sb.append(", password=");
        sb.append(this.LIZJ);
        sb.append(", captcha=");
        sb.append(this.LIZLLL);
        sb.append(", needLiteUser=");
        sb.append(this.LJ);
        sb.append(", needVcd=");
        sb.append(this.LJFF);
        sb.append(", needOpt=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C01H9
    public final Map<String, String> toMap() throws UnsupportedEncodingException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = this.LIZ;
        if (str != null && str.length() > 0) {
            String strEncryptWithXor = StringUtils.encryptWithXor(str);
            Intrinsics.checkNotNullExpressionValue(strEncryptWithXor, "encryptWithXor(...)");
            linkedHashMap.put("email", strEncryptWithXor);
        }
        String str2 = this.LIZIZ;
        if (str2 != null && str2.length() > 0) {
            String strEncryptWithXor2 = StringUtils.encryptWithXor(str2);
            Intrinsics.checkNotNullExpressionValue(strEncryptWithXor2, "encryptWithXor(...)");
            linkedHashMap.put("mobile", strEncryptWithXor2);
        }
        String str3 = this.LIZLLL;
        if (str3 != null && str3.length() > 0) {
            linkedHashMap.put("captcha", str3);
        }
        if (this.LJ) {
            linkedHashMap.put("user_api_need_combine", ProfileManager.VERSION);
        }
        if (this.LJFF) {
            linkedHashMap.put("is_vcd_multi_account", ProfileManager.VERSION);
        }
        if (this.LJI) {
            linkedHashMap.put("need_check_base_info", ProfileManager.VERSION);
        }
        String strEncryptWithXor3 = StringUtils.encryptWithXor(this.LIZJ);
        Intrinsics.checkNotNullExpressionValue(strEncryptWithXor3, "encryptWithXor(...)");
        linkedHashMap.put("password", strEncryptWithXor3);
        linkedHashMap.put("mix_mode", ProfileManager.VERSION);
        return linkedHashMap;
    }

    public C0UXR(String str, String str2, String password, boolean z, boolean z2, boolean z3, int i) {
        str = (i & 1) != 0 ? null : str;
        str2 = (i & 2) != 0 ? null : str2;
        z = (i & 16) != 0 ? false : z;
        z2 = (i & 32) != 0 ? false : z2;
        z3 = (i & 64) != 0 ? false : z3;
        Intrinsics.checkNotNullParameter(password, "password");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = password;
        this.LIZLLL = null;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = z3;
    }
}
