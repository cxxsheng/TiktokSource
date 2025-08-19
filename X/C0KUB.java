package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0KUB, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KUB extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "data", required = true)
    Object getData();

    @XBridgeParamField(isGetter = true, keyPath = "enableAppIdIsolation", required = false)
    Boolean getEnableAppIdIsolation();

    @XBridgeParamField(isGetter = true, keyPath = "expiredTime", required = false)
    Number getExpiredTime();

    @XBridgeParamField(isGetter = true, keyPath = "key", required = true)
    String getKey();
}
