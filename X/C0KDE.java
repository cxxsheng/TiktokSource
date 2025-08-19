package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0KDE, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KDE extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "businessCode", required = true)
    Number getBusinessCode();

    @XBridgeParamField(isGetter = false, keyPath = "businessCode", required = true)
    void setBusinessCode(Number number);
}
