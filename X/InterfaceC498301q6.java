package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.01q6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC498301q6 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "result", required = true)
    Boolean getResult();

    @XBridgeParamField(isGetter = false, keyPath = "result", required = true)
    void setResult(Boolean bool);
}
