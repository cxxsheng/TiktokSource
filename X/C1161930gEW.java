package X;

import com.bytedance.apm.ApmAgent;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0gEW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1161930gEW {
    @JvmStatic
    public static final void LIZ(String className, String method, String channel, String updateVersionCode, String msg, String ext) {
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(updateVersionCode, "updateVersionCode");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(ext, "ext");
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, className);
        jSONObject.putOpt("method_name", method);
        jSONObject.putOpt("msg", msg);
        jSONObject.putOpt("channel", channel);
        jSONObject.putOpt("ext", ext);
        jSONObject.putOpt("update_version_code", updateVersionCode);
        ApmAgent.monitorEvent("method_record_verify", jSONObject, new JSONObject(), new JSONObject());
    }
}
