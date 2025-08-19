package X;

import com.bytedance.android.monitorV2.util.JsonUtils;
import com.xiaomi.push.BuildConfig;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GVT, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GVT {
    public static JSONObject LIZ(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject != null) {
            String pid = JsonUtils.safeOptStr(jSONObject, "pid");
            Intrinsics.checkNotNullExpressionValue(pid, "pid");
            if (pid.length() > 0) {
                JsonUtils.safePut(jSONObject2, "pid", pid);
            }
            String bid = JsonUtils.safeOptStr(jSONObject, "bid");
            Intrinsics.checkNotNullExpressionValue(bid, "bid");
            if (bid.length() > 0) {
                JsonUtils.safePut(jSONObject2, "bid", bid);
            }
            JSONObject jSONObjectSafeOptJsonObj = JsonUtils.safeOptJsonObj(jSONObject, "context");
            if (jSONObjectSafeOptJsonObj != null) {
                Iterator<String> itKeys = jSONObjectSafeOptJsonObj.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "context.keys()");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object obj = jSONObjectSafeOptJsonObj.get(next);
                    if (obj != null && !(obj instanceof String)) {
                        JsonUtils.safePut(jSONObjectSafeOptJsonObj, next, obj.toString());
                    }
                }
                JsonUtils.safePut(jSONObject2, "context", jSONObjectSafeOptJsonObj);
            }
            String env = JsonUtils.safeOptStr(jSONObject, "env");
            Intrinsics.checkNotNullExpressionValue(env, "env");
            if (env.length() > 0) {
                JsonUtils.safePut(jSONObject2, "env", env);
            }
            String release = JsonUtils.safeOptStr(jSONObject, BuildConfig.BUILD_TYPE);
            Intrinsics.checkNotNullExpressionValue(release, "release");
            if (release.length() > 0) {
                JsonUtils.safePut(jSONObject2, BuildConfig.BUILD_TYPE, release);
            }
        }
        return jSONObject2;
    }
}
