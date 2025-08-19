package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0kQI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public interface InterfaceC1322990kQI extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "awemeId", required = true)
    String getAwemeId();

    @XBridgeParamField(isGetter = true, keyPath = "operation", required = true)
    String getOperation();
}
