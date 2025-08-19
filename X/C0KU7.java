package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0KU7, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KU7 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "status", required = false)
    String getStatus();

    @XBridgeParamField(isGetter = true, keyPath = "value", required = false)
    Object getValue();

    @XBridgeParamField(isGetter = false, keyPath = "status", required = false)
    void setStatus(String str);

    @XBridgeParamField(isGetter = false, keyPath = "value", required = false)
    void setValue(Object obj);
}
