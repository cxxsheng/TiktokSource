package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0cR3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1015940cR3 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "params", nestedClassType = InterfaceC1015930cR2.class, required = true)
    InterfaceC1015930cR2 getParams();

    @XBridgeParamField(isGetter = true, keyPath = "scope", required = false)
    Number getScope();
}
