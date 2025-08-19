package X;

import android.net.Uri;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.apm.ApmAgent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pTt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1517420pTt extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1517420pTt(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "reportCustomEvent";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        IMonitorReportService monitorService = getMonitorService();
        if (monitorService != null) {
            String strOptString = params.optString("service");
            if (strOptString != null && strOptString.length() != 0) {
                String strOptString2 = params.optString("trigger");
                if (strOptString2 != null && strOptString2.length() != 0) {
                    Object objProvideInstance = getContextProviderFactory().provideInstance(Uri.class);
                    JSONObject jSONObjectOptJSONObject = params.optJSONObject("category");
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString3 = jSONObjectOptJSONObject.optString("channel");
                        C1532150pre c1532150pre = C1532150pre.LJ;
                        c1532150pre.getClass();
                        Long latestChannelVersion = GeckoUtils.getLatestChannelVersion("offlineX", c1532150pre.LIZ(), strOptString3);
                        jSONObjectOptJSONObject.put("schema", String.valueOf(objProvideInstance));
                        jSONObjectOptJSONObject.put("gecko_version", latestChannelVersion);
                    } else {
                        jSONObjectOptJSONObject = null;
                    }
                    JSONObject jSONObjectOptJSONObject2 = params.optJSONObject("metrics");
                    JSONObject jSONObjectOptJSONObject3 = params.optJSONObject(MiPushMessage.KEY_EXTRA);
                    ReportInfo reportInfo = new ReportInfo(strOptString, null, null, null, null, Boolean.FALSE, null, null);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("trigger", strOptString2);
                    if (jSONObjectOptJSONObject != null) {
                        C0WC6.LIZ(jSONObject, jSONObjectOptJSONObject);
                    }
                    reportInfo.setCategory(jSONObject);
                    reportInfo.setMetrics(jSONObjectOptJSONObject2);
                    reportInfo.setExtra(jSONObjectOptJSONObject3);
                    monitorService.report(reportInfo);
                    ApmAgent.monitorEvent(strOptString, jSONObjectOptJSONObject, jSONObjectOptJSONObject2, jSONObjectOptJSONObject3);
                    iReturn.onSuccess(new JSONObject(), 1, "report success");
                    return;
                }
                str = "trigger empty";
            } else {
                str = "service empty";
            }
        } else {
            str = "state invalid";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("report error, reason: ");
        sb.append(str);
        iReturn.onFailed(0, StringBuilderCache.release(sb));
    }
}
