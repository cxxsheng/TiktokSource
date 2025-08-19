package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0hjG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1219430hjG extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "awemeIndex", required = true)
    Number getAwemeIndex();

    @XBridgeParamField(isGetter = true, keyPath = "cacheKey", required = false)
    String getCacheKey();

    @XBridgeParamField(isGetter = true, keyPath = "sessionId", required = false)
    String getSessionId();
}
