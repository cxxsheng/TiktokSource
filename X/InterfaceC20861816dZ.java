package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

@XBridgeParamModel
/* renamed from: X.16dZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public interface InterfaceC20861816dZ extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "conversationId", required = true)
    String getConversationId();

    @XBridgeParamField(isGetter = true, keyPath = "locationType", required = true)
    Number getLocationType();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_MESSAGE_ID, required = false)
    String getMessageId();

    @XBridgeParamField(isGetter = true, keyPath = "messageUuid", required = false)
    String getMessageUuid();
}
