package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0JNi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C495190JNi {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(BdpAppContext appContext, String eventName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        JsRuntime jsRuntime = ((JsRuntimeService) appContext.getService(JsRuntimeService.class)).getJsRuntime();
        if (jsRuntime != null) {
            C495200JNj c495200JNj = new C495200JNj();
            c495200JNj.LIZ.put("eventName", eventName);
            c495200JNj.LIZ.put("data", jSONObject);
            JSONObject json = new BdpCpApiInvokeParam(c495200JNj.LIZ).toJson().toJson();
            jsRuntime.sendJsonDataToJsCore("onGameBulletContainerEvent", json, null).start();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("callbackToTmg eventName=");
            sb.append(eventName);
            sb.append(" data=");
            sb.append(json);
            BdpLogger.i("GameBullet", StringBuilderCache.release(sb));
        }
    }
}
