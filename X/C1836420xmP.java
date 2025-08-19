package X;

import com.GlobalProxyLancet;
import com.im.platform.PlatformAbility;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0xmP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1836420xmP {
    @JvmStatic
    public static HashMap LIZ(int i, long j, String str) throws JSONException {
        HashMap map = new HashMap();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("source_app_id", PlatformAbility.LIZIZ.getApplication().getAppId());
        jSONObject.put("invitee", jSONObject2);
        if (j > 0) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("im_user_id", j);
            jSONObject.put("invitor", jSONObject3);
        }
        jSONObject.put("source_type", i);
        map.put("invitation", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        if (str != null) {
            map.put("ticket", str);
        }
        map.put("source_type_del_after_transfer", String.valueOf(i));
        return map;
    }
}
