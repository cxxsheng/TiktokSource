package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.13IY, reason: invalid class name */
/* loaded from: classes36.dex */
public interface C13IY extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "bizCode", required = true)
    String getBizCode();

    @XBridgeParamField(isGetter = true, keyPath = "schema", required = true)
    String getSchema();

    @XBridgeParamField(isGetter = true, keyPath = "spuID", required = true)
    String getSpuID();
}
