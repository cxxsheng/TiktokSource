package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0p0y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1499490p0y extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "result", required = true)
    String getResult();

    @XBridgeParamField(isGetter = false, keyPath = "result", required = true)
    void setResult(String str);
}
