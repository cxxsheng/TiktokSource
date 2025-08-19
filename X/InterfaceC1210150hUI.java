package X;

import com.bytedance.scene.Scene;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0hUI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1210150hUI extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "ban_colored_border", required = false)
    Boolean getBanColoredBorder();

    @XBridgeParamField(isGetter = true, keyPath = "logExtra", required = false)
    Map<String, Object> getLogExtra();

    @XBridgeParamField(isGetter = true, keyPath = Scene.SCENE_SERVICE, required = true)
    String getScene();

    @XBridgeParamField(isGetter = true, keyPath = "searchId", required = true)
    String getSearchId();
}
