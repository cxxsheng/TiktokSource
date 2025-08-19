package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0fCI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1122110fCI extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "result", required = true)
    Number getResult();

    @XBridgeParamField(isGetter = false, keyPath = "result", required = true)
    void setResult(Number number);
}
