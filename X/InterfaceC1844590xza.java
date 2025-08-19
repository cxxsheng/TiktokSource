package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.0xza, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1844590xza extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "data", nestedClassType = InterfaceC1844610xzc.class, required = true)
    List<InterfaceC1844610xzc> getData();

    @XBridgeParamField(isGetter = false, keyPath = "data", nestedClassType = InterfaceC1844610xzc.class, required = true)
    void setData(List<? extends InterfaceC1844610xzc> list);
}
