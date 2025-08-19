package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0xao, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1829230xao extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "appId", required = false)
    String getAppId();

    @XBridgeParamField(isGetter = true, keyPath = "carrier", required = false)
    String getCarrier();

    @XBridgeParamField(isGetter = true, keyPath = "token", required = false)
    String getToken();

    @XBridgeParamField(isGetter = false, keyPath = "appId", required = false)
    void setAppId(String str);

    @XBridgeParamField(isGetter = false, keyPath = "carrier", required = false)
    void setCarrier(String str);

    @XBridgeParamField(isGetter = false, keyPath = "token", required = false)
    void setToken(String str);
}
