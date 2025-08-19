package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.18FP, reason: invalid class name */
/* loaded from: classes40.dex */
public interface C18FP extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "ad_id", required = false)
    String getAdId();

    @XBridgeParamField(isGetter = true, keyPath = "biz_tag", required = true)
    String getBizTag();

    @XBridgeParamField(isGetter = true, keyPath = "cid", required = true)
    String getCid();

    @XBridgeParamField(isGetter = true, keyPath = "coupon_type", required = false)
    Number getCouponType();

    @XBridgeParamField(isGetter = true, keyPath = "product_id", required = false)
    String getProductId();

    @XBridgeParamField(isGetter = true, keyPath = "reqid", required = true)
    String getReqid();

    @XBridgeParamField(isGetter = true, keyPath = "room_id", required = false)
    String getRoomId();

    @XBridgeParamField(isGetter = true, keyPath = "token", required = true)
    String getToken();
}
