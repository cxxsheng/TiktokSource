package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0Ysw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public interface InterfaceC892430Ysw extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "heightRatio", required = false)
    Number getHeightRatio();

    @XBridgeParamField(isGetter = true, keyPath = "providerDocId", required = true)
    Number getProviderDocId();
}
