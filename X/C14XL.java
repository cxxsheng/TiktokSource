package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.14XL, reason: invalid class name */
/* loaded from: classes37.dex */
public interface C14XL extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "creationID", required = true)
    String getCreationID();
}
