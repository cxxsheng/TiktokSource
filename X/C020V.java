package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.020V, reason: invalid class name */
/* loaded from: classes.dex */
public interface C020V extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "business_id", required = true)
    String getBusinessId();
}
