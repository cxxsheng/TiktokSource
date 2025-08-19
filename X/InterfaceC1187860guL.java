package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0guL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1187860guL extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "allSelectedData", primitiveClassType = String.class, required = false)
    List<String> getAllSelectedData();

    @XBridgeParamField(isGetter = true, keyPath = "filterData", required = true)
    Map<String, Object> getFilterData();
}
