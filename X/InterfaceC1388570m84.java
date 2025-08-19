package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

@XBridgeParamModel
/* renamed from: X.0m84, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public interface InterfaceC1388570m84 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "couponId", required = false)
    String getCouponId();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_EXTRA, required = false)
    String getExtra();

    @XBridgeParamField(isGetter = true, keyPath = "outOrderId", required = true)
    String getOutOrderId();

    @XBridgeParamField(isGetter = true, keyPath = "redPacketId", required = false)
    String getRedPacketId();

    @XBridgeParamField(isGetter = true, keyPath = "redPacketNum", required = false)
    Number getRedPacketNum();
}
