package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.scene.Scene;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0opH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1492240opH extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "extraParams", required = false)
    Map<String, Object> getExtraParams();

    @XBridgeParamField(isGetter = true, keyPath = "method", required = false)
    String getMethod();

    @XBridgeParamField(isGetter = true, keyPath = "preloadConfig", nestedClassType = InterfaceC1492430opa.class, required = true)
    InterfaceC1492430opa getPreloadConfig();

    @XBridgeParamField(isGetter = true, keyPath = Scene.SCENE_SERVICE, required = false)
    String getScene();

    @XBridgeParamField(isGetter = true, keyPath = "schema", required = true)
    String getSchema();
}
