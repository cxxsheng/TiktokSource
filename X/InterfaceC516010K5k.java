package X;

import com.bytedance.scene.Scene;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0K5k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC516010K5k extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "feature_collection", required = true)
    String getFeatureCollection();

    @XBridgeParamField(isGetter = true, keyPath = Scene.SCENE_SERVICE, required = false)
    String getScene();

    @XBridgeParamField(isGetter = true, keyPath = "strategy", required = false)
    Number getStrategy();
}
