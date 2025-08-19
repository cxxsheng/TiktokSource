package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeStringEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0K90, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0K90 extends XBaseParamModel {
    @XBridgeStringEnum(option = {"setOff", "setOn", "setRenewed"})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "action", required = true)
    String getAction();

    @XBridgeParamField(isGetter = true, keyPath = "bubbleID", required = true)
    String getBubbleID();

    @XBridgeParamField(isGetter = true, keyPath = "conversationID", required = true)
    String getConversationID();

    @XBridgeParamField(isGetter = true, keyPath = "conversationShortID", required = true)
    String getConversationShortID();

    @XBridgeParamField(isGetter = true, keyPath = "conversationType", required = true)
    Number getConversationType();

    @XBridgeParamField(isGetter = true, keyPath = "expireTime", required = false)
    String getExpireTime();
}
