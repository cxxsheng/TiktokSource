package X;

import com.bytedance.android.monitorV2.DataReporter;
import com.bytedance.android.monitorV2.dataprocessor.TypedDataDispatcher;
import com.bytedance.android.monitorV2.util.JsonUtils;
import com.bytedance.android.monitorV2.webview.IHybridMonitor;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import org.json.JSONObject;

/* renamed from: X.1GWy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2337971GWy {
    public final Map<String, C1GX5> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("jsbError", new C1GX5() { // from class: X.1GX2
        @Override // X.C1GX5
        public final boolean LIZ(JSONObject jSONObject, JSONObject jSONObject2) {
            return JsonUtils.safeCompareArgs(JsonUtils.safeOptJsonObj(jSONObject2, "nativeInfo"), JsonUtils.safeOptJsonObj(jSONObject, "nativeInfo"), "bridge_name", "error_code", PushMessageHelper.ERROR_MESSAGE);
        }
    }), TuplesKt.to("fetchError", new C1GX5() { // from class: X.1GX0
        @Override // X.C1GX5
        public final boolean LIZ(JSONObject jSONObject, JSONObject jSONObject2) {
            return JsonUtils.safeCompareArgs(JsonUtils.safeOptJsonObj(jSONObject2, "nativeInfo"), JsonUtils.safeOptJsonObj(jSONObject, "nativeInfo"), "url", "method", "status_code", "request_error_code", "request_error_msg", "error_no", "error_msg");
        }
    }), TuplesKt.to("nativeError", new C1GX5() { // from class: X.1GX1
        @Override // X.C1GX5
        public final boolean LIZ(JSONObject jSONObject, JSONObject jSONObject2) {
            return JsonUtils.safeCompareArgs(JsonUtils.safeOptJsonObj(jSONObject2, "nativeInfo"), JsonUtils.safeOptJsonObj(jSONObject, "nativeInfo"), Scene.SCENE_SERVICE, "error_code", "error_msg", "http_status");
        }
    }), TuplesKt.to("jsbPerf", new C1GX5() { // from class: X.1GX3
        @Override // X.C1GX5
        public final boolean LIZ(JSONObject jSONObject, JSONObject jSONObject2) {
            return JsonUtils.safeCompareArgs(JsonUtils.safeOptJsonObj(jSONObject2, "nativeInfo"), JsonUtils.safeOptJsonObj(jSONObject, "nativeInfo"), "bridge_name", "status_code", "status_description");
        }
    }), TuplesKt.to("custom", new C1GX5() { // from class: X.1GX4
        @Override // X.C1GX5
        public final boolean LIZ(JSONObject jSONObject, JSONObject jSONObject2) {
            return JsonUtils.safeCompare(jSONObject2, jSONObject);
        }
    }));
    public JSONObject LIZIZ;
    public int LIZJ;
    public String LIZLLL;
    public String LJ;
    public IHybridMonitor LJFF;

    public final void LIZ() {
        int i = this.LIZJ;
        if (i > 0) {
            JsonUtils.safePut(this.LIZIZ, "native_repeat_count", i);
            TypedDataDispatcher typedDataDispatcher = DataReporter.LIZ;
            DataReporter.LIZLLL(this.LJFF, this.LIZIZ, this.LIZLLL, this.LJ, null);
            this.LIZJ = 0;
        }
    }
}
