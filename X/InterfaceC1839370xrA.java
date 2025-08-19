package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0xrA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1839370xrA extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "conversationId", required = false)
    String getConversationId();

    @XBridgeParamField(isGetter = true, keyPath = "conversationName", required = false)
    String getConversationName();

    @XBridgeParamField(isGetter = true, keyPath = "status", required = true)
    Number getStatus();

    @XBridgeParamField(isGetter = false, keyPath = "conversationId", required = false)
    void setConversationId(String str);

    @XBridgeParamField(isGetter = false, keyPath = "conversationName", required = false)
    void setConversationName(String str);

    @XBridgeParamField(isGetter = false, keyPath = "status", required = true)
    void setStatus(Number number);
}
