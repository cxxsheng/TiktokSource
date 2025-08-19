package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0xk4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1834970xk4 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "conversationId", required = true)
    String getConversationId();

    @XBridgeParamField(isGetter = false, keyPath = "conversationId", required = true)
    void setConversationId(String str);
}
