package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;

/* renamed from: X.0y6b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1848940y6b extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "avatar", required = false)
    String getAvatar();

    @XBridgeParamField(isGetter = true, keyPath = "name", required = false)
    String getName();

    @XBridgeParamField(isGetter = true, keyPath = "secUid", required = false)
    String getSecUid();

    @XBridgeParamField(isGetter = true, keyPath = "uid", required = false)
    String getUid();

    @XBridgeParamField(isGetter = false, keyPath = "avatar", required = false)
    void setAvatar(String str);

    @XBridgeParamField(isGetter = false, keyPath = "name", required = false)
    void setName(String str);

    @XBridgeParamField(isGetter = false, keyPath = "secUid", required = false)
    void setSecUid(String str);

    @XBridgeParamField(isGetter = false, keyPath = "uid", required = false)
    void setUid(String str);
}
