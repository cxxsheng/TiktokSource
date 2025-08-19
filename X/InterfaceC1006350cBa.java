package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0cBa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1006350cBa extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "area", required = false)
    String getArea();

    @XBridgeParamField(isGetter = true, keyPath = "cardType", required = false)
    Number getCardType();

    @XBridgeParamField(isGetter = true, keyPath = "entranceName", required = true)
    String getEntranceName();

    @XBridgeParamField(isGetter = true, keyPath = "module", required = true)
    String getModule();

    @XBridgeParamField(isGetter = true, keyPath = "pageType", required = true)
    Number getPageType();

    @XBridgeParamField(isGetter = true, keyPath = "targetView", required = false)
    String getTargetView();
}
