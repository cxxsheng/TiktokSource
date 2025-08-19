package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0cBN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1006220cBN extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "pageType", required = false)
    Number getPageType();

    @XBridgeParamField(isGetter = true, keyPath = "popupType", required = false)
    Number getPopupType();
}
