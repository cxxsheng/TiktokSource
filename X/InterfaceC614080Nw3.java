package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0Nw3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public interface InterfaceC614080Nw3 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "data", required = true)
    Map<String, Object> getData();

    @XBridgeParamField(isGetter = true, keyPath = "optimization", required = true)
    Number getOptimization();
}
