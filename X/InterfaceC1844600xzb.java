package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0xzb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1844600xzb extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "avatar", required = true)
    String getAvatar();

    @XBridgeParamField(isGetter = true, keyPath = "cType", required = true)
    String getCType();

    @XBridgeParamField(isGetter = true, keyPath = "cid", required = true)
    String getCid();

    @XBridgeParamField(isGetter = true, keyPath = "name", required = true)
    String getName();

    @XBridgeParamField(isGetter = false, keyPath = "avatar", required = true)
    void setAvatar(String str);

    @XBridgeParamField(isGetter = false, keyPath = "cType", required = true)
    void setCType(String str);

    @XBridgeParamField(isGetter = false, keyPath = "cid", required = true)
    void setCid(String str);

    @XBridgeParamField(isGetter = false, keyPath = "name", required = true)
    void setName(String str);
}
