package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0KEE, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KEE extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "cpsTrack", required = true)
    String getCpsTrack();

    @XBridgeParamField(isGetter = true, keyPath = "productID", required = false)
    String getProductID();

    @XBridgeParamField(isGetter = true, keyPath = "roomID", required = false)
    String getRoomID();
}
