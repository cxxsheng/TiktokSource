package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0kQ4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public interface InterfaceC1322850kQ4 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "currentState", required = true)
    Boolean getCurrentState();

    @XBridgeParamField(isGetter = true, keyPath = "delayEffectState", required = true)
    Number getDelayEffectState();

    @XBridgeParamField(isGetter = false, keyPath = "currentState", required = true)
    void setCurrentState(Boolean bool);

    @XBridgeParamField(isGetter = false, keyPath = "delayEffectState", required = true)
    void setDelayEffectState(Number number);
}
