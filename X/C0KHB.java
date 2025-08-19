package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0KHB, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KHB extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "cardType", required = true)
    Number getCardType();

    @XBridgeParamField(isGetter = true, keyPath = "isMute", required = true)
    boolean isMute();
}
