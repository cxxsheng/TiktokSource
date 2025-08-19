package X;

import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.security.SensitiveErrorCode;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Idm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C475350Idm {
    public final String LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final C475360Idn LJ;
    public final boolean LJFF;
    public final long LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C475350Idm)) {
            return false;
        }
        C475350Idm c475350Idm = (C475350Idm) obj;
        return Intrinsics.areEqual(this.LIZ, c475350Idm.LIZ) && this.LIZIZ == c475350Idm.LIZIZ && this.LIZJ == c475350Idm.LIZJ && Intrinsics.areEqual(this.LIZLLL, c475350Idm.LIZLLL) && Intrinsics.areEqual(this.LJ, c475350Idm.LJ) && this.LJFF == c475350Idm.LJFF && this.LJI == c475350Idm.LJI;
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C475360Idn c475360Idn = this.LJ;
        int iHashCode3 = (iHashCode2 + (c475360Idn != null ? c475360Idn.hashCode() : 0)) * 31;
        int i = this.LJFF ? 1231 : 1237;
        long j = this.LJI;
        return ((iHashCode3 + i) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() throws JSONException {
        Integer numValueOf;
        SensitiveErrorCode sensitiveErrorCode;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("model", this.LIZ);
        jSONObject.put("processed", this.LIZIZ);
        jSONObject.put("score", this.LIZJ);
        jSONObject.put("model_res", this.LIZLLL);
        C475360Idn c475360Idn = this.LJ;
        String str = null;
        if (c475360Idn != null && (sensitiveErrorCode = c475360Idn.a) != null) {
            numValueOf = Integer.valueOf(sensitiveErrorCode.getCode());
        } else {
            numValueOf = null;
        }
        jSONObject.put("err_code", numValueOf);
        C475360Idn c475360Idn2 = this.LJ;
        if (c475360Idn2 != null) {
            str = c475360Idn2.b;
        }
        jSONObject.put("err_msg", str);
        jSONObject.put("duration", this.LJI);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "json.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public C475350Idm(String model, boolean z, int i, String str, C475360Idn c475360Idn, boolean z2, long j) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
        this.LIZIZ = z;
        this.LIZJ = i;
        this.LIZLLL = str;
        this.LJ = c475360Idn;
        this.LJFF = z2;
        this.LJI = j;
    }
}
