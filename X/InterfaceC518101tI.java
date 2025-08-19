package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.01tI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC518101tI extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "key", required = false)
    String getKey();

    @XBridgeParamField(isGetter = true, keyPath = "rootId", required = true)
    String getRootId();

    @XBridgeParamField(isGetter = true, keyPath = "sessionId", required = true)
    String getSessionId();

    @XBridgeParamField(isGetter = true, keyPath = "type", required = false)
    String getType();
}
