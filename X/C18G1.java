package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.18G1, reason: invalid class name */
/* loaded from: classes40.dex */
public interface C18G1 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "convId", required = true)
    String getConvId();

    @XBridgeParamField(isGetter = true, keyPath = "secUid", required = true)
    String getSecUid();

    @XBridgeParamField(isGetter = true, keyPath = "uid", required = true)
    String getUid();
}
