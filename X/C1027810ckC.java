package X;

import com.GlobalProxyLancet;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ckC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1027810ckC {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZ(String str, String carrierSource) throws JSONException {
        JSONObject jSONObjectLJ;
        Intrinsics.checkNotNullParameter(carrierSource, "carrierSource");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (str == null || (jSONObjectLJ = C1027390cjW.LJ(str)) == null) {
            return null;
        }
        JSONObject jSONObjectLJ2 = C1027390cjW.LJ(jSONObjectLJ.optString("entrance_info"));
        if (jSONObjectLJ2 != null) {
            jSONObjectLJ2.put("carrier_source", carrierSource);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJ2);
        }
        jSONObjectLJ.put("entrance_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJ);
    }
}
