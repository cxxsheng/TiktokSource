package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0KU6, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KU6 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "enableAppIdIsolation", required = false)
    Boolean getEnableAppIdIsolation();

    @XBridgeParamField(isGetter = true, keyPath = "key", required = true)
    String getKey();
}
