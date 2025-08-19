package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.18GC, reason: invalid class name */
/* loaded from: classes40.dex */
public interface C18GC extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "avatarUrl", required = true)
    String getAvatarUrl();

    @XBridgeParamField(isGetter = true, keyPath = "nickname", required = true)
    String getNickname();

    @XBridgeParamField(isGetter = true, keyPath = "uid", required = true)
    String getUid();

    @XBridgeParamField(isGetter = true, keyPath = "isSelf", required = true)
    Boolean isSelf();

    @XBridgeParamField(isGetter = false, keyPath = "avatarUrl", required = true)
    void setAvatarUrl(String str);

    @XBridgeParamField(isGetter = false, keyPath = "nickname", required = true)
    void setNickname(String str);

    @XBridgeParamField(isGetter = false, keyPath = "isSelf", required = true)
    void setSelf(Boolean bool);

    @XBridgeParamField(isGetter = false, keyPath = "uid", required = true)
    void setUid(String str);
}
