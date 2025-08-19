package X;

import com.bytedance.scene.Scene;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0KDx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC518220KDx extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "custom_params", required = false)
    Map<String, Object> getCustomParams();

    @XBridgeParamField(isGetter = true, keyPath = "method", required = false)
    Number getMethod();

    @XBridgeParamField(isGetter = true, keyPath = "roomID", required = false)
    String getRoomID();

    @XBridgeParamField(isGetter = true, keyPath = Scene.SCENE_SERVICE, required = false)
    String getScene();

    @XBridgeParamField(isGetter = true, keyPath = "service", required = false)
    Number getService();
}
