package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.01q0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC497701q0 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "kefu_state", required = true)
    Number getKefuState();

    @XBridgeParamField(isGetter = false, keyPath = "kefu_state", required = true)
    void setKefuState(Number number);
}
