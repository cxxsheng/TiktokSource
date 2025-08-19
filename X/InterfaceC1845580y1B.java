package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0y1B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1845580y1B extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "avatar", required = false)
    String getAvatar();

    @XBridgeParamField(isGetter = true, keyPath = "followStatus", required = false)
    Number getFollowStatus();

    @XBridgeParamField(isGetter = true, keyPath = "id", required = false)
    String getId();

    @XBridgeParamField(isGetter = true, keyPath = "name", required = false)
    String getName();

    @XBridgeParamField(isGetter = true, keyPath = "number", required = false)
    Number getNumber();

    @XBridgeParamField(isGetter = true, keyPath = "secUid", required = false)
    String getSecUid();

    @XBridgeParamField(isGetter = true, keyPath = "type", required = false)
    String getType();

    @XBridgeParamField(isGetter = true, keyPath = "uid", required = false)
    String getUid();

    @XBridgeParamField(isGetter = true, keyPath = "isGroup", required = false)
    Boolean isGroup();

    @XBridgeParamField(isGetter = false, keyPath = "avatar", required = false)
    void setAvatar(String str);

    @XBridgeParamField(isGetter = false, keyPath = "followStatus", required = false)
    void setFollowStatus(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "isGroup", required = false)
    void setGroup(Boolean bool);

    @XBridgeParamField(isGetter = false, keyPath = "id", required = false)
    void setId(String str);

    @XBridgeParamField(isGetter = false, keyPath = "name", required = false)
    void setName(String str);

    @XBridgeParamField(isGetter = false, keyPath = "number", required = false)
    void setNumber(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "secUid", required = false)
    void setSecUid(String str);

    @XBridgeParamField(isGetter = false, keyPath = "type", required = false)
    void setType(String str);

    @XBridgeParamField(isGetter = false, keyPath = "uid", required = false)
    void setUid(String str);
}
