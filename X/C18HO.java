package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.18HO, reason: invalid class name */
/* loaded from: classes40.dex */
public interface C18HO extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "chainsId", required = true)
    String getChainsId();

    @XBridgeParamField(isGetter = true, keyPath = "conversationId", required = true)
    String getConversationId();
}
