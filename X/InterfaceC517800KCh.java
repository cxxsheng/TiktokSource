package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0KCh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC517800KCh extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "result", required = false)
    String getResult();

    @XBridgeParamField(isGetter = false, keyPath = "result", required = false)
    void setResult(String str);
}
