package X;

import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0kGI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1316790kGI implements IJavaMethod {
    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    public final void call(JsMsg request, JSONObject response) throws JSONException {
        C1314450kCW c1314450kCWLIZIZ;
        Object objLIZ;
        Object objLIZJ;
        Object objLIZIZ;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        JSONObject jSONObject = request.params;
        if (jSONObject == null) {
            return;
        }
        AntiAddictionNoticeComponent.a.getClass();
        C1317600kHb c1317600kHb = AntiAddictionNoticeComponent.i.LIZLLL;
        String strOptString = jSONObject.optString("remind_type");
        if (Intrinsics.areEqual(strOptString, "sleep")) {
            c1314450kCWLIZIZ = c1317600kHb.LIZJ();
        } else if (Intrinsics.areEqual(strOptString, "rest")) {
            c1314450kCWLIZIZ = c1317600kHb.LIZIZ();
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setCurrentSelectedVideo 无效类型 type=");
            sb.append(strOptString);
            C1316930kGW.LJ(StringBuilderCache.release(sb));
            c1314450kCWLIZIZ = null;
        }
        response.put("remind_type", strOptString);
        Object obj = "";
        if (c1314450kCWLIZIZ == null || (objLIZ = c1314450kCWLIZIZ.LIZ()) == null) {
            objLIZ = "";
        }
        response.put("aid", objLIZ);
        if (c1314450kCWLIZIZ == null || (objLIZJ = c1314450kCWLIZIZ.LIZJ()) == null) {
            objLIZJ = "";
        }
        response.put("primary_title", objLIZJ);
        if (c1314450kCWLIZIZ != null && (objLIZIZ = c1314450kCWLIZIZ.LIZIZ()) != null) {
            obj = objLIZIZ;
        }
        response.put("secondary_title", obj);
    }
}
