package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ue9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781340Ue9 {
    public final JSONObject LIZ = new JSONObject();

    public final void LIZ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj != null) {
            try {
                JSONObject jSONObject = this.LIZ;
                if (jSONObject == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("jsonObject");
                }
                jSONObject.put(key, obj);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.co.fastloader.EventUtil$Reporter", "pu", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
