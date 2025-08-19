package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0p8B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1503960p8B extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "result", required = true)
    Number getResult();

    @XBridgeParamField(isGetter = false, keyPath = "result", required = true)
    void setResult(Number number);
}
