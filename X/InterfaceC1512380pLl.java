package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0pLl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1512380pLl extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "avatarUrl", required = false)
    String getAvatarUrl();

    @XBridgeParamField(isGetter = true, keyPath = "displayName", required = false)
    String getDisplayName();

    @XBridgeParamField(isGetter = true, keyPath = "nickName", required = false)
    String getNickName();

    @XBridgeParamField(isGetter = true, keyPath = "secUid", required = true)
    String getSecUid();

    @XBridgeParamField(isGetter = true, keyPath = "uid", required = true)
    String getUid();

    @XBridgeParamField(isGetter = true, keyPath = "userName", required = false)
    String getUserName();

    @XBridgeParamField(isGetter = false, keyPath = "avatarUrl", required = false)
    void setAvatarUrl(String str);

    @XBridgeParamField(isGetter = false, keyPath = "displayName", required = false)
    void setDisplayName(String str);

    @XBridgeParamField(isGetter = false, keyPath = "nickName", required = false)
    void setNickName(String str);

    @XBridgeParamField(isGetter = false, keyPath = "secUid", required = true)
    void setSecUid(String str);

    @XBridgeParamField(isGetter = false, keyPath = "uid", required = true)
    void setUid(String str);

    @XBridgeParamField(isGetter = false, keyPath = "userName", required = false)
    void setUserName(String str);
}
