package X;

import android.content.Context;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.jvm.internal.ALambdaS0S4200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* renamed from: X.0L1S, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L1S {
    public static void LIZ(Context context, String hasOutput, String shootWay) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(hasOutput, "hasOutput");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        C1281390jLC c1281390jLC = new C1281390jLC("personal_homepage", "startRecordFromProfile", "个人页开拍入口");
        OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"m.l.plugin.tools_plugin"}, c1281390jLC);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("has_output", hasOutput);
        jSONObject.put("request_from", shootWay);
        if (!TextUtils.isEmpty(null)) {
            jSONObject.put("lite_guide_content", (Object) null);
        }
        AsyncService asyncService = ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class));
        asyncService.withDialog(context);
        asyncService.loadingRoute("/plugin/tools/shoot");
        asyncService.setSnapshot(c1281390jLC);
        asyncService.execute(new ALambdaS0S4200000_12(context, "personal_homepage", shootWay, jSONObject, hasOutput, (String) null, 1));
    }
}
