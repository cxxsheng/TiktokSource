package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0ggj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1179420ggj extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "imprExtra", required = true)
    String getImprExtra();

    @XBridgeParamField(isGetter = true, keyPath = "maskType", required = true)
    String getMaskType();

    @XBridgeParamField(isGetter = true, keyPath = "maskedClickRecom", required = true)
    String getMaskedClickRecom();

    @XBridgeParamField(isGetter = true, keyPath = "preSearchId", required = true)
    String getPreSearchId();
}
