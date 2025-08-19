package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.scene.Scene;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0oo6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1491510oo6 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "data", required = false)
    Map<String, Object> getData();

    @XBridgeParamField(isGetter = true, keyPath = "defaultIndex", required = false)
    Number getDefaultIndex();

    @XBridgeParamField(isGetter = true, keyPath = "logParams", required = false)
    Map<String, Object> getLogParams();

    @XBridgeParamField(isGetter = true, keyPath = Scene.SCENE_SERVICE, required = true)
    String getScene();

    @XBridgeParamField(isGetter = true, keyPath = "traceSessionId", required = true)
    String getTraceSessionId();

    @XBridgeParamField(isGetter = true, keyPath = "uniqueId", required = false)
    String getUniqueId();

    @XBridgeParamField(isGetter = true, keyPath = "useDefaultBounce", required = false)
    Boolean getUseDefaultBounce();
}
