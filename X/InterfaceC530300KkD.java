package X;

import com.bytedance.scene.Scene;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0KkD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC530300KkD extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "conId", required = true)
    String getConId();

    @XBridgeParamField(isGetter = true, keyPath = "conShortId", required = true)
    String getConShortId();

    @XBridgeParamField(isGetter = true, keyPath = "featureEnable", required = true)
    boolean getFeatureEnable();

    @XBridgeParamField(isGetter = true, keyPath = Scene.SCENE_SERVICE, required = false)
    String getScene();

    @XBridgeParamField(isGetter = true, keyPath = "isOpen", required = true)
    boolean isOpen();

    @XBridgeParamField(isGetter = true, keyPath = "isOpenMemory", required = true)
    boolean isOpenMemory();
}
