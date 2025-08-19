package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeCreateThreadStrategy;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeInitConfig;
import com.bytedance.ies.ugc.aweme.cube.mob.PoiLynxKitReportInfo;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GEk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2333151GEk {
    public static final CoroutineDispatcher LIZ(CubeCreateThreadStrategy cubeCreateThreadStrategy) {
        Intrinsics.checkNotNullParameter(cubeCreateThreadStrategy, "<this>");
        int i = C1905190zZK.LIZ[cubeCreateThreadStrategy.ordinal()];
        if (i != 1) {
            if (i != 2) {
                CoroutineScope coroutineScope = C0M06.LIZ;
                return C0M06.LIZLLL;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
        }
        return Dispatchers.getMain();
    }

    public static final int LIZJ(CubeConfig cubeConfig) {
        Intrinsics.checkNotNullParameter(cubeConfig, "<this>");
        return (((((cubeConfig.getActivity().hashCode() * 31) + cubeConfig.getScene().hashCode()) * 31) + cubeConfig.getCubeInitConfig().hashCode()) * 31) + cubeConfig.getLynxInitConfig().hashCode();
    }

    public static final void LIZIZ(CubeConfig cubeConfig, Throwable th, long j, boolean z, boolean z2, String str, int i) throws JSONException {
        String scene;
        boolean z3;
        String message;
        String name;
        CubeInitConfig cubeInitConfig;
        Activity activity;
        JSONObject jSONObject = new JSONObject();
        String enterFrom = null;
        if (cubeConfig != null) {
            scene = cubeConfig.getScene();
        } else {
            scene = null;
        }
        jSONObject.put("cube_key", scene);
        if (th == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        jSONObject.put("status", C1007370cDE.LIZLLL(Boolean.valueOf(z3)));
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        jSONObject.put(PushMessageHelper.ERROR_MESSAGE, message);
        jSONObject.put("is_precreate", C1007370cDE.LIZLLL(Boolean.valueOf(z)));
        jSONObject.put("is_preload", C1007370cDE.LIZLLL(Boolean.valueOf(z2)));
        if (cubeConfig != null && (activity = cubeConfig.getActivity()) != null) {
            name = activity.getClass().getName();
        } else {
            name = null;
        }
        jSONObject.put("activity_class", name);
        if (str == null) {
            str = "unknown";
        }
        jSONObject.put("session_id", str);
        jSONObject.put("cube_create_retry_count", String.valueOf(i));
        if (cubeConfig != null && (cubeInitConfig = cubeConfig.getCubeInitConfig()) != null) {
            enterFrom = cubeInitConfig.getEnterFrom();
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("duration", j);
        PoiLynxKitReportInfo poiLynxKitReportInfo = new PoiLynxKitReportInfo(null, null, jSONObject2, jSONObject, enterFrom);
        poiLynxKitReportInfo.setEventName("cube_instance_create");
        C1GEU.LIZIZ(poiLynxKitReportInfo);
    }
}
