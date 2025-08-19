package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;

/* renamed from: X.1GRu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public interface InterfaceC2336631GRu extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "coupon_ids", required = false)
    String getCouponIds();

    @XBridgeParamField(isGetter = true, keyPath = "extra_request_params", required = false)
    String getExtraRequestParams();

    @XBridgeParamField(isGetter = true, keyPath = "from_position", required = false)
    String getFromPosition();
}
