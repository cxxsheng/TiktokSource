package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0oyR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1497920oyR extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "coupon_ids", required = false)
    String getCoupon_ids();

    @XBridgeParamField(isGetter = true, keyPath = "enter_from", required = true)
    String getEnter_from();

    @XBridgeParamField(isGetter = true, keyPath = "lynx_url", required = true)
    String getLynx_url();

    @XBridgeParamField(isGetter = true, keyPath = "source_type", required = false)
    String getSource_type();
}
