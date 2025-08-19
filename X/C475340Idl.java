package X;

import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.security.SensitiveErrorCode;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Idl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C475340Idl {
    public final List<C475350Idm> LIZ;
    public final String LIZIZ;
    public final C475360Idn LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C475340Idl() {
        this((List) null, (C475360Idn) (0 == true ? 1 : 0), 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C475340Idl)) {
            return false;
        }
        C475340Idl c475340Idl = (C475340Idl) obj;
        return Intrinsics.areEqual(this.LIZ, c475340Idl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c475340Idl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c475340Idl.LIZJ);
    }

    public final int hashCode() {
        List<C475350Idm> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C475360Idn c475360Idn = this.LIZJ;
        return iHashCode2 + (c475360Idn != null ? c475360Idn.hashCode() : 0);
    }

    public final String toString() throws JSONException {
        Integer numValueOf;
        SensitiveErrorCode sensitiveErrorCode;
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        List<C475350Idm> list = this.LIZ;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(((C475350Idm) it.next()).toString());
            }
        }
        jSONObject.put("model_infos", jSONArray);
        jSONObject.put("source_uri", this.LIZIZ);
        C475360Idn c475360Idn = this.LIZJ;
        String str = null;
        if (c475360Idn != null && (sensitiveErrorCode = c475360Idn.a) != null) {
            numValueOf = Integer.valueOf(sensitiveErrorCode.getCode());
        } else {
            numValueOf = null;
        }
        jSONObject.put("err_code", numValueOf);
        C475360Idn c475360Idn2 = this.LIZJ;
        if (c475360Idn2 != null) {
            str = c475360Idn2.b;
        }
        jSONObject.put("err_msg", str);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "json.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public C475340Idl(List<C475350Idm> list, String str, C475360Idn c475360Idn) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = c475360Idn;
    }

    public /* synthetic */ C475340Idl(List list, C475360Idn c475360Idn, int i) {
        this((List<C475350Idm>) ((i & 1) != 0 ? null : list), (String) null, (i & 4) != 0 ? null : c475360Idn);
    }
}
