package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0oym, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1498130oym extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "cj_data", nestedClassType = InterfaceC1498140oyn.class, required = false)
    InterfaceC1498140oyn getCjData();

    @XBridgeParamField(isGetter = false, keyPath = "cj_data", nestedClassType = InterfaceC1498140oyn.class, required = false)
    void setCjData(InterfaceC1498140oyn interfaceC1498140oyn);
}
