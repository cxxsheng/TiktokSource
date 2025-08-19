package X;

import com.bytedance.common.push.BaseJson;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.common.support.service.IPushConfigurationService;
import com.ss.android.message.util.ToolUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HC1, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HC1 extends BaseJson implements C0HC2 {
    @Override // X.C0HC2
    public void onClientAiParalysisEvent() throws JSONException {
        IPushConfigurationService pushConfigurationService = PushCommonSupport.getInstance().getPushConfigurationService();
        JSONObject jSONObject = new JSONObject();
        add(jSONObject, "client_timestamp", System.currentTimeMillis());
        add(jSONObject, "process_alive_duration", System.currentTimeMillis() - pushConfigurationService.getCurProcessStartTimeStamp());
        add(jSONObject, "process", ToolUtils.LJIIJ(pushConfigurationService.getPushCommonConfiguration().mApplication));
        C0HZ3.LJIJJLI.LJII().onEventV3("bdpush_client_ai_paralysis", jSONObject);
    }
}
