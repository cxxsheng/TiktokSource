package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0fum, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1149690fum extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "version_code", required = true)
    String getVersion_code();

    @XBridgeParamField(isGetter = true, keyPath = "version_name", required = true)
    String getVersion_name();

    @XBridgeParamField(isGetter = true, keyPath = "is_install", required = true)
    Number is_install();

    @XBridgeParamField(isGetter = false, keyPath = "version_code", required = true)
    void setVersion_code(String str);

    @XBridgeParamField(isGetter = false, keyPath = "version_name", required = true)
    void setVersion_name(String str);

    @XBridgeParamField(isGetter = false, keyPath = "is_install", required = true)
    void set_install(Number number);
}
