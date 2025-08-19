package com.bytedance.android.btm.api.tool;

import android.content.Context;
import com.bytedance.android.btm.api.model.EventModelV1;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class EmptyDebugToolService implements IDebugToolService {
    @Override // com.bytedance.android.btm.api.tool.IDebugToolService
    public void initBcmConfigAbility(ISettingHandler iSettingHandler) {
    }

    @Override // com.bytedance.android.btm.api.tool.IDebugToolService
    public void initBcmSettingAbility(ISettingHandler iSettingHandler) {
    }

    @Override // com.bytedance.android.btm.api.tool.IDebugToolService
    public void onEventIntercepted(EventModelV1 eventModelV1) {
    }

    @Override // com.bytedance.android.btm.api.tool.IDebugToolService
    public void onLogReceived(String str, String str2) {
    }

    @Override // com.bytedance.android.btm.api.tool.IDebugToolService
    public void onRequestIntercepted(ToolNetRequestModel toolNetRequestModel) {
    }

    @Override // com.bytedance.android.btm.api.tool.IDebugToolService
    public void updateBcmChainInfo(JSONObject jSONObject) {
    }

    @Override // com.bytedance.android.btm.api.tool.IDebugToolService
    public void updateSchemaPathInfo(JSONObject jSONObject) {
    }

    @Override // com.bytedance.android.btm.api.tool.IDebugToolService
    public IPanelService getPanelService() {
        return new IPanelService() { // from class: com.bytedance.android.btm.api.tool.EmptyDebugToolService.getPanelService.1
            @Override // com.bytedance.android.btm.api.tool.IPanelService
            public boolean enabled() {
                return false;
            }

            @Override // com.bytedance.android.btm.api.tool.IPanelService
            /* renamed from: switch, reason: not valid java name */
            public boolean mo259switch(Context context, boolean z) {
                return false;
            }
        };
    }
}
