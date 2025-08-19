package X;

import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.depend.OnSettingUpdateCallback;
import com.bytedance.ies.ugc.aweme.ttsetting.TTSettingDataManager;
import com.bytedance.ies.ugc.aweme.ttsetting.TTSettingJSONObjectCallback;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1DSR, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DSR {
    public static String LIZ;
    public static OnSettingUpdateCallback LIZIZ;

    static {
        TTSettingDataManager.INSTANCE.registerTTSettingDataJSONObjectCallback(new TTSettingJSONObjectCallback() { // from class: X.1DSS
            @Override // com.bytedance.ies.ugc.aweme.ttsetting.TTSettingJSONObjectCallback
            public final void onFailed(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // com.bytedance.ies.ugc.aweme.ttsetting.TTSettingJSONObjectCallback
            public final void onSuccess(JSONObject jSONObject) {
                JSONObject jSONObjectOptJSONObject;
                if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("btm_pattern_config")) != null) {
                    String str = C1DSR.LIZ;
                    C1DSR.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                    OnSettingUpdateCallback onSettingUpdateCallback = C1DSR.LIZIZ;
                    if (onSettingUpdateCallback != null) {
                        onSettingUpdateCallback.callback();
                    }
                }
            }
        });
    }
}
