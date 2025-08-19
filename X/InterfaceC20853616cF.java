package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.16cF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public interface InterfaceC20853616cF extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "conversationId", required = true)
    String getConversationId();

    @XBridgeParamField(isGetter = true, keyPath = "msgId", required = true)
    String getMsgId();

    @XBridgeParamField(isGetter = true, keyPath = "uid", required = true)
    String getUid();

    @XBridgeParamField(isGetter = true, keyPath = "isDigg", required = true)
    boolean isDigg();
}
