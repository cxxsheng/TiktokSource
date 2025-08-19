package X;

import com.bytedance.android.xr.utils.XrApiUtilsKt;
import com.bytedance.android.xrsdk.api.host.applog.IXQAppLogApi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0xIG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1817730xIG {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Boolean bool, String str, String str2, String str3, Integer num, String str4, String str5, int i) throws JSONException {
        String str6;
        JSONObject params = null;
        if ((i & 1) != 0) {
            bool = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            num = null;
        }
        if ((i & 32) != 0) {
            str4 = null;
        }
        if ((i & 64) != 0) {
            str5 = null;
        }
        if ((i & 128) != 0) {
            params = new JSONObject();
        }
        Intrinsics.checkNotNullParameter(params, "params");
        if (bool != null) {
            try {
                if (bool.booleanValue()) {
                    str6 = ProfileManager.VERSION;
                } else {
                    str6 = "0";
                }
                params.put("is_success", str6);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.ch.ev.cha56", "lrtvdev1api", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (str != null) {
            params.put("error_code", str);
        }
        if (str2 != null) {
            params.put("error_interval_code", str2);
        }
        if (str3 != null) {
            params.put("api_path", str3);
        }
        if (num != null) {
            params.put("duration", num.intValue());
        }
        if (str4 != null) {
            params.put("source", str4);
        }
        if (str5 != null) {
            params.put("video_invisible", str5);
        }
        IXQAppLogApi iXQAppLogApiLIZ = XrApiUtilsKt.LIZ();
        if (iXQAppLogApiLIZ != null) {
            iXQAppLogApiLIZ.onEventV3("rtv_dev_api", params);
        }
    }
}
