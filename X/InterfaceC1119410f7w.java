package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0f7w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1119410f7w extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "operationType", required = true)
    String getOperationType();

    @XBridgeParamField(isGetter = true, keyPath = "signal", nestedClassType = InterfaceC1119430f7y.class, required = true)
    List<InterfaceC1119430f7y> getSignal();

    @XBridgeParamField(isGetter = true, keyPath = "source", required = false)
    String getSource();
}
