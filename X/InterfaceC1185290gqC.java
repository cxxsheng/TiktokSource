package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0gqC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1185290gqC extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "address_type", required = false)
    Number getAddressType();

    @XBridgeParamField(isGetter = true, keyPath = "need_detail", required = false)
    Boolean getNeedDetail();
}
