package X;

import com.bytedance.scene.Scene;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0Va6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public interface InterfaceC804310Va6 extends XBaseParamModel {
    @XBridgeParamField(keyPath = "concrete_from", required = false)
    String getConcreteFrom();

    @XBridgeParamField(keyPath = Scene.SCENE_SERVICE)
    String getScene();
}
