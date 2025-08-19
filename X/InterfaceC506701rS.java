package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.01rS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC506701rS extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "animated", required = false)
    Number getAnimated();

    @XBridgeParamField(isGetter = true, keyPath = "is_popup", required = true)
    Number isPopup();
}
