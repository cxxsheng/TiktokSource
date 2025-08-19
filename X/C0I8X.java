package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I8X, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I8X extends C0I92 {
    public final JSONArray LJIIJJI() throws JSONException {
        C0I8V c0i8v = (C0I8V) this.LJ;
        c0i8v.getClass();
        JSONArray jSONArray = C0I8W.LJIIJ;
        if (jSONArray == null) {
            try {
                JSONArray jSONArrayLJIILLIIL = C453330HjM.LJIILLIIL(c0i8v.LIZ);
                if (!TextUtils.isEmpty(c0i8v.LJ)) {
                    String str = c0i8v.LJ;
                    if (jSONArrayLJIILLIIL.length() != 0) {
                        for (int i = 0; i < jSONArrayLJIILLIIL.length(); i++) {
                            JSONObject jSONObjectOptJSONObject = jSONArrayLJIILLIIL.optJSONObject(i);
                            if (jSONObjectOptJSONObject != null) {
                                String strOptString = jSONObjectOptJSONObject.optString("id");
                                if (!TextUtils.isEmpty(strOptString)) {
                                    jSONObjectOptJSONObject.remove("id");
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(strOptString);
                                    sb.append(str);
                                    jSONObjectOptJSONObject.put("id", StringBuilderCache.release(sb));
                                }
                            }
                        }
                    }
                }
                C0I8W.LJIIJ = jSONArrayLJIILLIIL;
                return jSONArrayLJIILLIIL;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dev4.DeviceParamsProvider", "getUdIdList", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return jSONArray;
    }

    public C0I8X(Context context, boolean z) {
        super(context, z);
    }
}
