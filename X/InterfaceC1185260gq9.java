package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import java.util.Map;

/* renamed from: X.0gq9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1185260gq9 extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "address", required = true)
    Map<String, Object> getAddress();

    @XBridgeParamField(isGetter = true, keyPath = "address_type", required = false)
    Number getAddressType();

    @XBridgeParamField(isGetter = true, keyPath = "biz_code", required = true)
    String getBizCode();

    @XBridgeParamField(isGetter = true, keyPath = "latest_address", required = false)
    Map<String, Object> getLatestAddress();

    @XBridgeParamField(isGetter = true, keyPath = "is_main_page", required = false)
    Boolean isMainPage();

    @XBridgeParamField(isGetter = false, keyPath = "address", required = true)
    void setAddress(Map<String, ? extends Object> map);

    @XBridgeParamField(isGetter = false, keyPath = "address_type", required = false)
    void setAddressType(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "biz_code", required = true)
    void setBizCode(String str);

    @XBridgeParamField(isGetter = false, keyPath = "latest_address", required = false)
    void setLatestAddress(Map<String, ? extends Object> map);

    @XBridgeParamField(isGetter = false, keyPath = "is_main_page", required = false)
    void setMainPage(Boolean bool);
}
