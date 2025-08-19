package X;

import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VKg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C800150VKg {
    public static C800170VKi LIZ;

    static {
        DeviceRegisterManager.addOnDeviceConfigUpdateListener(new DeviceRegisterManager.OnDeviceConfigUpdateListener() { // from class: X.0VKh
            @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
            public final void onDeviceRegistrationInfoChanged(String str, String str2) {
            }

            @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
            public final void onDidLoadLocally(boolean z) {
            }

            @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
            public final void onRemoteConfigUpdate(boolean z, boolean z2) throws JSONException {
                Function1<Boolean, Unit> function1;
                C800170VKi c800170VKi = C800150VKg.LIZ;
                if (c800170VKi != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("result_value", z ? 1 : 0);
                    jSONObject.put("duration", System.currentTimeMillis() - c800170VKi.LIZIZ);
                    jSONObject.put("is_network_connected", c800170VKi.LIZJ ? 1 : 0);
                    jSONObject.put("access", c800170VKi.LIZLLL);
                    jSONObject.put("is_init", c800170VKi.LJ ? 1 : 0);
                    C800150VKg.LIZIZ("login_register_device_result", jSONObject);
                    WeakReference<Function1<Boolean, Unit>> weakReference = c800170VKi.LIZ;
                    if (weakReference != null && (function1 = weakReference.get()) != null) {
                        function1.invoke(Boolean.valueOf(z));
                    }
                }
                C800150VKg.LIZ = null;
            }
        });
    }

    public static boolean LIZ() {
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        if (StringExtKt.isNotNullOrEmpty(strTryGetDeviceId) && !Intrinsics.areEqual(strTryGetDeviceId, "null")) {
            return true;
        }
        return false;
    }

    public static void LIZJ() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("has_device_id", LIZ() ? 1 : 0);
        LIZIZ("login_success_device_id_status", jSONObject);
    }

    public static void LIZIZ(String str, JSONObject jSONObject) throws JSONException {
        jSONObject.put("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, jSONObject, "com.ss.android.ugc.aweme.account.business.experiment.LoginDidCheckControl", "com.ss.android.ugc.aweme.account.business.experiment.LoginDidCheckControl", "monitor", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
    }
}
