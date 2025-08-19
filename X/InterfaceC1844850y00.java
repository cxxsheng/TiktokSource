package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;

/* renamed from: X.0y00, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1844850y00 extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "avatar", required = true)
    String getAvatar();

    @XBridgeParamField(isGetter = true, keyPath = "conversationId", required = false)
    String getConversationId();

    @XBridgeParamField(isGetter = true, keyPath = "followStatus", required = false)
    Number getFollowStatus();

    @XBridgeParamField(isGetter = true, keyPath = "gender", required = false)
    String getGender();

    @XBridgeParamField(isGetter = true, keyPath = "name", required = true)
    String getName();

    @XBridgeParamField(isGetter = true, keyPath = "secUid", required = false)
    String getSecUid();

    @XBridgeParamField(isGetter = true, keyPath = "type", required = false)
    Number getType();

    @XBridgeParamField(isGetter = true, keyPath = "uid", required = false)
    String getUid();

    @XBridgeParamField(isGetter = false, keyPath = "avatar", required = true)
    void setAvatar(String str);

    @XBridgeParamField(isGetter = false, keyPath = "conversationId", required = false)
    void setConversationId(String str);

    @XBridgeParamField(isGetter = false, keyPath = "followStatus", required = false)
    void setFollowStatus(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "gender", required = false)
    void setGender(String str);

    @XBridgeParamField(isGetter = false, keyPath = "name", required = true)
    void setName(String str);

    @XBridgeParamField(isGetter = false, keyPath = "secUid", required = false)
    void setSecUid(String str);

    @XBridgeParamField(isGetter = false, keyPath = "type", required = false)
    void setType(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "uid", required = false)
    void setUid(String str);
}
