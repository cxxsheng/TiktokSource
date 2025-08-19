package X;

import com.bytedance.scene.Scene;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0cKa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1011930cKa extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "poiIds", primitiveClassType = String.class, required = false)
    List<String> getPoiIds();

    @XBridgeParamField(isGetter = true, keyPath = Scene.SCENE_SERVICE, required = true)
    String getScene();
}
