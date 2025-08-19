package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.0guO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1187890guO extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "allSelectedData", primitiveClassType = String.class, required = false)
    List<String> getAllSelectedData();

    @XBridgeParamField(isGetter = true, keyPath = "selectedData", primitiveClassType = String.class, required = false)
    List<String> getSelectedData();

    @XBridgeParamField(isGetter = false, keyPath = "allSelectedData", primitiveClassType = String.class, required = false)
    void setAllSelectedData(List<String> list);

    @XBridgeParamField(isGetter = false, keyPath = "selectedData", primitiveClassType = String.class, required = false)
    void setSelectedData(List<String> list);
}
