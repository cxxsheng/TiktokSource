package X;

import com.bytedance.scene.Scene;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeDefaultValue;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0xas, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1829270xas extends XBaseParamModel {
    @XBridgeParamField(defaultValue = @XBridgeDefaultValue(boolValue = true), keyPath = "ignoreCache", required = false)
    Boolean getIgnoreCache();

    @XBridgeParamField(keyPath = Scene.SCENE_SERVICE, required = true)
    String getScene();
}
