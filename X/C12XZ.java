package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.12XZ, reason: invalid class name */
/* loaded from: classes35.dex */
public interface C12XZ extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "networkQuality", required = true)
    Number getNetworkQuality();

    @XBridgeParamField(isGetter = true, keyPath = "networkType", required = true)
    Number getNetworkType();

    @XBridgeParamField(isGetter = false, keyPath = "networkQuality", required = true)
    void setNetworkQuality(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "networkType", required = true)
    void setNetworkType(Number number);
}
