package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0kGK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1316810kGK implements IJavaMethod {
    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    public final void call(JsMsg request, JSONObject response) throws JSONException {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        JSONObject jSONObject = request.params;
        if (jSONObject == null) {
            return;
        }
        String type = jSONObject.optString("remind_type");
        if (!Intrinsics.areEqual(type, "sleep") && !Intrinsics.areEqual(type, "rest")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getLastSelectedVideo 无效类型 type=");
            sb.append(type);
            C1316930kGW.LJ(StringBuilderCache.release(sb));
            return;
        }
        AntiAddictionNoticeComponent.a.getClass();
        C1317600kHb c1317600kHb = AntiAddictionNoticeComponent.i.LIZLLL;
        c1317600kHb.getClass();
        Intrinsics.checkNotNullParameter(type, "type");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("key_user_config_cache_");
        sb2.append(type);
        sb2.append('_');
        sb2.append(c1317600kHb.LIZ);
        try {
            String string = C1317600kHb.LJJJJJ.getString(StringBuilderCache.release(sb2), "");
            if (string != null && !StringsKt__StringsKt.isBlank(string)) {
                JSONObject jSONObject2 = new JSONObject(string);
                Iterator<String> itKeys = jSONObject2.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    response.put(next, jSONObject2.opt(next));
                }
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.rem1.imp1.per2.dis2", "gusconca", "java/lang/Exception", ProfileManager.VERSION);
            C1316930kGW.LJ("fail to parse user config cache for " + type);
        }
        response.put("remind_type", type);
        response.put("value", -1);
        response.put("aid", "");
        response.put("primary_title", "");
        response.put("secondary_title", "");
    }
}
