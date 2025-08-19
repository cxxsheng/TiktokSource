package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0fEz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1123780fEz extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "conversationId", required = true)
    String getConversationId();

    @XBridgeParamField(isGetter = true, keyPath = "imDynamicPatch", required = true)
    Map<String, Object> getImDynamicPatch();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_MESSAGE_ID, required = false)
    String getMessageId();

    @XBridgeParamField(isGetter = true, keyPath = "openMode", required = true)
    Number getOpenMode();

    @XBridgeParamField(isGetter = true, keyPath = "shouldForbidMsgScroll", required = false)
    Number getShouldForbidMsgScroll();

    @XBridgeParamField(isGetter = true, keyPath = "timeout", required = false)
    Number getTimeout();
}
