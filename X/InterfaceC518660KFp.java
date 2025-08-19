package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0KFp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC518660KFp extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "convShortId", required = true)
    String getConvShortId();

    @XBridgeParamField(isGetter = true, keyPath = "responseResult", required = true)
    Number getResponseResult();
}
