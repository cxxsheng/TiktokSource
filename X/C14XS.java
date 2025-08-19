package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.14XS, reason: invalid class name */
/* loaded from: classes37.dex */
public interface C14XS extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "latitude", required = true)
    Number getLatitude();

    @XBridgeParamField(isGetter = true, keyPath = "longitude", required = true)
    Number getLongitude();

    @XBridgeParamField(isGetter = false, keyPath = "latitude", required = true)
    void setLatitude(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "longitude", required = true)
    void setLongitude(Number number);
}
