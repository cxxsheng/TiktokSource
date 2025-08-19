package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0K9h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC517020K9h extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "conversationShortId", required = true)
    String getConversationShortId();

    @XBridgeParamField(isGetter = true, keyPath = "messageClientId", required = true)
    String getMessageClientId();

    @XBridgeParamField(isGetter = true, keyPath = "targetUserId", required = true)
    String getTargetUserId();
}
