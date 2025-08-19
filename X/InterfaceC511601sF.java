package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.01sF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC511601sF extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "mic_state", required = true)
    Boolean getMicState();

    @XBridgeParamField(isGetter = false, keyPath = "mic_state", required = true)
    void setMicState(Boolean bool);
}
