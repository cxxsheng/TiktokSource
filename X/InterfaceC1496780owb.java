package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0owb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1496780owb extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "closeWhenJoinFail", required = false)
    Boolean getCloseWhenJoinFail();

    @XBridgeParamField(isGetter = true, keyPath = "conversationId", required = true)
    String getConversationId();

    @XBridgeParamField(isGetter = true, keyPath = "customizedButtonTitle", required = false)
    String getCustomizedButtonTitle();

    @XBridgeParamField(isGetter = true, keyPath = "dontShowToast", required = false)
    Boolean getDontShowToast();

    @XBridgeParamField(isGetter = true, keyPath = "extraMobs", required = false)
    Map<String, Object> getExtraMobs();

    @XBridgeParamField(isGetter = true, keyPath = "needTransferToGroup", required = false)
    String getNeedTransferToGroup();

    @XBridgeParamField(isGetter = true, keyPath = "secUid", required = true)
    String getSecUid();

    @XBridgeParamField(isGetter = true, keyPath = "source", required = true)
    String getSource();
}
