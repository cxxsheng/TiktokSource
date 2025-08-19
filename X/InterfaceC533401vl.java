package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.01vl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC533401vl extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "function", required = true)
    String getFunction();

    @XBridgeParamField(isGetter = true, keyPath = "params", nestedClassType = InterfaceC533501vm.class, required = true)
    InterfaceC533501vm getParams();
}
