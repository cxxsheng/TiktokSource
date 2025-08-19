package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0xar, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1829260xar extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "carrier", required = false)
    String getCarrier();

    @XBridgeParamField(isGetter = true, keyPath = "phone", required = false)
    String getPhone();

    @XBridgeParamField(isGetter = false, keyPath = "carrier", required = false)
    void setCarrier(String str);

    @XBridgeParamField(isGetter = false, keyPath = "phone", required = false)
    void setPhone(String str);
}
