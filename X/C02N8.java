package X;

import com.bytedance.ies.tools.prefetch.INetworkExecutor;
import com.bytedance.ies.tools.prefetch.PrefetchProcess;
import com.bytedance.ies.tools.prefetch.PrefetchRequest;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.02N8, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02N8 {
    public static PrefetchProcess LIZ(JSONObject jSONObject) {
        String string = JSONObjectProtectorUtils.getString(jSONObject, "page_url");
        Intrinsics.checkExpressionValueIsNotNull(string, "requestObject.getString(\"page_url\")");
        JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "request");
        Intrinsics.checkExpressionValueIsNotNull(jSONObject2, "requestObject.getJSONObject(\"request\")");
        PrefetchProcess prefetchProcess = new PrefetchProcess(string, new PrefetchRequest(jSONObject2), JSONObjectProtectorUtils.getLong(jSONObject, "timestamp"), JSONObjectProtectorUtils.getLong(jSONObject, "expires"));
        JSONObject jSONObject3 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "response");
        INetworkExecutor.HttpResponse httpResponse = new INetworkExecutor.HttpResponse();
        Intrinsics.checkExpressionValueIsNotNull(jSONObject3, "this");
        prefetchProcess.setResponse(httpResponse.fromJSONObject$prefetch_release(jSONObject3));
        return prefetchProcess;
    }
}
