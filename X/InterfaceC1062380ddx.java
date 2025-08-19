package X;

import com.bytedance.scene.Scene;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeStringEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0ddx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1062380ddx extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "defaultValue", required = false)
    String getDefaultValue();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_EXTRA, required = false)
    Map<String, Object> getExtra();

    @XBridgeParamField(isGetter = true, keyPath = "maxLength", required = false)
    Number getMaxLength();

    @XBridgeParamField(isGetter = true, keyPath = "placeholder", required = false)
    String getPlaceholder();

    @XBridgeStringEnum(option = {"default", "hotspot", "danmaku", "welfare"})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = Scene.SCENE_SERVICE, required = true)
    String getScene();
}
