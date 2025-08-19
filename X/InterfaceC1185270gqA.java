package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.0gqA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1185270gqA extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "address_list", nestedClassType = InterfaceC1185260gq9.class, required = true)
    List<InterfaceC1185260gq9> getAddressList();

    @XBridgeParamField(isGetter = false, keyPath = "address_list", nestedClassType = InterfaceC1185260gq9.class, required = true)
    void setAddressList(List<? extends InterfaceC1185260gq9> list);
}
