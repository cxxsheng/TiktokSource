package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.094l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23548094l {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(long j, String str, int i, String str2, String str3, String str4, String str5) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("url_path", str);
        jSONObject.put("error_code", i);
        jSONObject.put(PushMessageHelper.ERROR_MESSAGE, str4);
        jSONObject.put("query_duration", j);
        jSONObject.put("tab_name", str3);
        jSONObject.put("action", str2);
        jSONObject.put("log_id", str5);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dev_pad_channel_net_query", jSONObject, "com.ss.android.ugc.aweme.pad_impl.mob.PadMobNetHelper", "com.ss.android.ugc.aweme.pad_impl.mob.PadMobNetHelper", "mobNetResponse", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;J)V", "0");
    }
}
