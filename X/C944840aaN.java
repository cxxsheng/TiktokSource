package X;

import android.os.Build;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0aaN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C944840aaN extends BaseMonitor {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJIIZILJ(String schema, String methodName, int i, String errorMsg, JSONObject jSONObject, int i2) throws JSONException {
        String str;
        String url;
        int iHostAppId;
        if ((i2 & 1) != 0) {
            str = "unknown";
        } else {
            str = "annie";
        }
        if ((i2 & 2) != 0) {
            schema = "";
        }
        if ((i2 & 4) != 0) {
            url = "";
        } else {
            url = null;
        }
        if ((i2 & 8) != 0) {
            methodName = "";
        }
        int iAppId = 0;
        if ((i2 & 16) != 0) {
            i = 0;
        }
        if ((i2 & 32) != 0) {
            errorMsg = "";
        }
        if ((i2 & 64) != 0) {
            jSONObject = null;
        }
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        BaseMonitor.LJIILJJIL(jSONObject, "device_name", Build.MODEL);
        IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
        if (iMiddleWareHostContext != null) {
            iHostAppId = iMiddleWareHostContext.hostAppId();
        } else {
            iHostAppId = 0;
        }
        BaseMonitor.LJIILJJIL(jSONObject, "host_app_id", String.valueOf(iHostAppId));
        IMiddleWareHostContext iMiddleWareHostContext2 = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
        if (iMiddleWareHostContext2 != null) {
            iAppId = iMiddleWareHostContext2.appId();
        }
        BaseMonitor.LJIILJJIL(jSONObject, "webcast_app_id", String.valueOf(iAppId));
        BaseMonitor.LJIILJJIL(jSONObject, "container_type", str);
        BaseMonitor.LJIILJJIL(jSONObject, "schema", schema);
        BaseMonitor.LJIILJJIL(jSONObject, "url", url);
        BaseMonitor.LJIILJJIL(jSONObject, "method_name", methodName);
        BaseMonitor.LJIILJJIL(jSONObject, "error_msg", errorMsg);
        C936910aNa.LJIIJJI("ttlive_monitor_container", i, null, jSONObject);
    }
}
