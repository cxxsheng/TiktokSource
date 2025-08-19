package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0hjV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1219580hjV extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "awemeIndex", required = true)
    Number getAwemeIndex();

    @XBridgeParamField(isGetter = true, keyPath = "cacheKey", required = true)
    String getCacheKey();

    @XBridgeParamField(isGetter = true, keyPath = "containerId", required = true)
    String getContainerId();

    @XBridgeParamField(isGetter = true, keyPath = "enterFrom", required = true)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "logExtra", required = true)
    Map<String, Object> getLogExtra();

    @XBridgeParamField(isGetter = true, keyPath = "sessionId", required = true)
    String getSessionId();
}
