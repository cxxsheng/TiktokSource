package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.01tF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC517801tF extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "key", required = false)
    String getKey();

    @XBridgeParamField(isGetter = true, keyPath = "parentSessionId", required = false)
    String getParentSessionId();

    @XBridgeParamField(isGetter = true, keyPath = "rootId", required = true)
    String getRootId();

    @XBridgeParamField(isGetter = true, keyPath = "sessionId", required = true)
    String getSessionId();

    @XBridgeParamField(isGetter = true, keyPath = "type", required = false)
    String getType();

    @XBridgeParamField(isGetter = true, keyPath = "value", required = true)
    Map<String, Object> getValue();
}
