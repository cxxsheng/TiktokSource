package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0KDI, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KDI extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "hasAdd", required = true)
    Boolean getHasAdd();

    @XBridgeParamField(isGetter = false, keyPath = "hasAdd", required = true)
    void setHasAdd(Boolean bool);
}
