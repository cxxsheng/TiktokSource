package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0L2G, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0L2G extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "conversationID", required = true)
    String getConversationID();

    @XBridgeParamField(isGetter = true, keyPath = "conversationShortId", required = true)
    String getConversationShortId();

    @XBridgeParamField(isGetter = true, keyPath = "msgId", required = true)
    String getMsgId();
}
