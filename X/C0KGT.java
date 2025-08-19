package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0KGT, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KGT extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "data", required = false)
    Object getData();

    @XBridgeParamField(isGetter = false, keyPath = "data", required = false)
    void setData(Object obj);
}
