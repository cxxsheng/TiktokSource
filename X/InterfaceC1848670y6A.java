package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0y6A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1848670y6A extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "avatarUrl", required = false)
    String getAvatarUrl();

    @XBridgeParamField(isGetter = true, keyPath = "cid", required = false)
    String getCid();

    @XBridgeParamField(isGetter = true, keyPath = "name", required = false)
    String getName();

    @XBridgeParamField(isGetter = true, keyPath = "secUid", required = false)
    String getSecUid();

    @XBridgeParamField(isGetter = true, keyPath = "uid", required = false)
    String getUid();

    @XBridgeParamField(isGetter = false, keyPath = "avatarUrl", required = false)
    void setAvatarUrl(String str);

    @XBridgeParamField(isGetter = false, keyPath = "cid", required = false)
    void setCid(String str);

    @XBridgeParamField(isGetter = false, keyPath = "name", required = false)
    void setName(String str);

    @XBridgeParamField(isGetter = false, keyPath = "secUid", required = false)
    void setSecUid(String str);

    @XBridgeParamField(isGetter = false, keyPath = "uid", required = false)
    void setUid(String str);
}
