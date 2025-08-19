package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.14XI, reason: invalid class name */
/* loaded from: classes37.dex */
public interface C14XI extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "bizCode", required = true)
    String getBizCode();

    @XBridgeParamField(isGetter = true, keyPath = "poiId", required = true)
    String getPoiId();

    @XBridgeParamField(isGetter = true, keyPath = "spuId", required = true)
    String getSpuId();
}
