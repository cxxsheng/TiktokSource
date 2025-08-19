package com.bytedance.android.btm.api.tool;

import com.bytedance.android.btm.api.model.EventModelV1;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public interface IDebugToolService {
    IPanelService getPanelService();

    void initBcmConfigAbility(ISettingHandler iSettingHandler);

    void initBcmSettingAbility(ISettingHandler iSettingHandler);

    void onEventIntercepted(EventModelV1 eventModelV1);

    void onLogReceived(String str, String str2);

    void onRequestIntercepted(ToolNetRequestModel toolNetRequestModel);

    void updateBcmChainInfo(JSONObject jSONObject);

    void updateSchemaPathInfo(JSONObject jSONObject);
}
