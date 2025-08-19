package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0O9Q, reason: invalid class name */
/* loaded from: classes7.dex */
public interface C0O9Q extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "couponScene", required = true)
    Number getCouponScene();

    @XBridgeParamField(isGetter = true, keyPath = "productID", required = true)
    String getProductID();
}
