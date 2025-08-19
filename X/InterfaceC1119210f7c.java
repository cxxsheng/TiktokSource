package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0f7c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1119210f7c extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "activityID", required = true)
    String getActivityID();

    @XBridgeParamField(isGetter = true, keyPath = "campaignTaskId", required = true)
    String getCampaignTaskId();

    @XBridgeParamField(isGetter = true, keyPath = "campaignTaskToken", required = true)
    String getCampaignTaskToken();
}
