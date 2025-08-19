package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.01q4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC498101q4 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "result", required = true)
    Boolean getResult();

    @XBridgeParamField(isGetter = false, keyPath = "result", required = true)
    void setResult(Boolean bool);
}
