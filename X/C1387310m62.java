package X;

import X.C13NO;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0m62, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1387310m62<T extends C13NO> {
    public final List<T> LIZ;
    public final List<T> LIZIZ;
    public final String LIZJ;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("input_bitrate_set", LIZIZ(this.LIZ));
            jSONObject.put("output_bitrate_set", LIZIZ(this.LIZIZ));
            jSONObject.put("filter_name", this.LIZJ);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.ses.ses6", "gbit1fild", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public static String LIZIZ(List list) {
        StringBuilder sb = new StringBuilder();
        if (list != null && list.size() > 0) {
            sb.append(((C13NO) list.get(0)).getGearName());
            for (int i = 1; i < list.size(); i++) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(((C13NO) list.get(i)).getGearName());
            }
        }
        return sb.toString();
    }

    public C1387310m62(List<T> list, List<T> list2, String str) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = str;
    }
}
