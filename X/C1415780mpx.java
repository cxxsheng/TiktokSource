package X;

import com.bytedance.android.annie.service.appruntime.DegradeStatus;
import com.bytedance.android.annie.service.bridge.JSBridgeService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0mpx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1415780mpx {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(DegradeStatus degradeStatus) {
        Intrinsics.checkNotNullParameter(degradeStatus, "degradeStatus");
        JSBridgeService.INSTANCE.sendEventToAllJsBridges("onDegradeRecovered", LIZJ(degradeStatus, 0));
    }

    public static JSONObject LIZJ(DegradeStatus degradeStatus, int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", degradeStatus.getStatus());
        if (degradeStatus == DegradeStatus.liveDegrade && i > 0) {
            jSONObject.put("level", i);
        }
        return jSONObject;
    }

    public static void LIZ(DegradeStatus degradeStatus, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 1;
        }
        Intrinsics.checkNotNullParameter(degradeStatus, "degradeStatus");
        JSBridgeService.INSTANCE.sendEventToAllJsBridges("onDegradeHappened", LIZJ(degradeStatus, i));
    }
}
