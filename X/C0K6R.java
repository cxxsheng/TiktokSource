package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0K6R, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0K6R extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "expireTime", required = true)
    Number getExpireTime();

    @XBridgeParamField(isGetter = true, keyPath = "mobParams", required = true)
    String getMobParams();

    @XBridgeParamField(isGetter = true, keyPath = "type", required = true)
    String getType();

    @XBridgeParamField(isGetter = true, keyPath = "url", required = true)
    String getUrl();
}
