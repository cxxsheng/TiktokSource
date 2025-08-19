package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0ox2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1497050ox2 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "cardStatus", required = false)
    Number getCardStatus();

    @XBridgeParamField(isGetter = true, keyPath = "enterFrom", required = true)
    Number getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "token", required = true)
    String getToken();
}
