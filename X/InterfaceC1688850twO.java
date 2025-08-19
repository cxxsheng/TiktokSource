package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0twO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public interface InterfaceC1688850twO extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "autoEnterFullscreen", required = false)
    Boolean getAutoEnterFullscreen();

    @XBridgeParamField(isGetter = true, keyPath = "awemeIndex", required = true)
    Number getAwemeIndex();

    @XBridgeParamField(isGetter = true, keyPath = "cacheKey", required = true)
    String getCacheKey();

    @XBridgeParamField(isGetter = true, keyPath = "canScroll", required = false)
    Boolean getCanScroll();

    @XBridgeParamField(isGetter = true, keyPath = "componentId", required = true)
    String getComponentId();

    @XBridgeParamField(isGetter = true, keyPath = "eventType", required = true)
    String getEventType();

    @XBridgeParamField(isGetter = true, keyPath = "pausePlay", required = false)
    Boolean getPausePlay();

    @XBridgeParamField(isGetter = true, keyPath = "sessionId", required = true)
    String getSessionId();
}
