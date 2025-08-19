package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;

/* renamed from: X.16dO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public interface InterfaceC20860716dO extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "avatar", required = true)
    String getAvatar();

    @XBridgeParamField(isGetter = true, keyPath = "conversationId", required = true)
    String getConversationId();

    @XBridgeParamField(isGetter = true, keyPath = "memberCount", required = true)
    Number getMemberCount();

    @XBridgeParamField(isGetter = true, keyPath = "name", required = true)
    String getName();

    @XBridgeParamField(isGetter = true, keyPath = "ownerID", required = true)
    String getOwnerID();

    @XBridgeParamField(isGetter = false, keyPath = "avatar", required = true)
    void setAvatar(String str);

    @XBridgeParamField(isGetter = false, keyPath = "conversationId", required = true)
    void setConversationId(String str);

    @XBridgeParamField(isGetter = false, keyPath = "memberCount", required = true)
    void setMemberCount(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "name", required = true)
    void setName(String str);

    @XBridgeParamField(isGetter = false, keyPath = "ownerID", required = true)
    void setOwnerID(String str);
}
