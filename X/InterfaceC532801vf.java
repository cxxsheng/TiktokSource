package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.01vf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC532801vf extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "business_id", required = true)
    String getBusinessId();

    @XBridgeParamField(isGetter = true, keyPath = "type", required = true)
    Number getType();
}
