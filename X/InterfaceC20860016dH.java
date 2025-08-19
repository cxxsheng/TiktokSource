package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;

/* renamed from: X.16dH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public interface InterfaceC20860016dH extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "conversationId", required = false)
    String getConversationId();

    @XBridgeParamField(isGetter = true, keyPath = "msgId", required = true)
    String getMsgId();

    @XBridgeParamField(isGetter = true, keyPath = "uid", required = false)
    String getUid();

    @XBridgeParamField(isGetter = false, keyPath = "conversationId", required = false)
    void setConversationId(String str);

    @XBridgeParamField(isGetter = false, keyPath = "msgId", required = true)
    void setMsgId(String str);

    @XBridgeParamField(isGetter = false, keyPath = "uid", required = false)
    void setUid(String str);
}
