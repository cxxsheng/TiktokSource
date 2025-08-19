package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.1GRL, reason: invalid class name */
/* loaded from: classes48.dex */
public interface C1GRL extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "avatarURL", required = false)
    String getAvatarURL();

    @XBridgeParamField(isGetter = true, keyPath = "nickName", required = false)
    String getNickName();

    @XBridgeParamField(isGetter = true, keyPath = "secUserID", required = false)
    String getSecUserID();

    @XBridgeParamField(isGetter = true, keyPath = "shortID", required = false)
    String getShortID();

    @XBridgeParamField(isGetter = true, keyPath = "userID", required = false)
    String getUserID();

    @XBridgeParamField(isGetter = true, keyPath = "isBoundPhone", required = false)
    Boolean isBoundPhone();

    @XBridgeParamField(isGetter = false, keyPath = "avatarURL", required = false)
    void setAvatarURL(String str);

    @XBridgeParamField(isGetter = false, keyPath = "isBoundPhone", required = false)
    void setBoundPhone(Boolean bool);

    @XBridgeParamField(isGetter = false, keyPath = "nickName", required = false)
    void setNickName(String str);

    @XBridgeParamField(isGetter = false, keyPath = "secUserID", required = false)
    void setSecUserID(String str);

    @XBridgeParamField(isGetter = false, keyPath = "shortID", required = false)
    void setShortID(String str);

    @XBridgeParamField(isGetter = false, keyPath = "userID", required = false)
    void setUserID(String str);
}
