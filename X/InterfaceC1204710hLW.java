package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0hLW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1204710hLW extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "conversationId", required = true)
    String getConversationId();

    @XBridgeParamField(isGetter = true, keyPath = "searchId", required = true)
    String getSearchId();
}
