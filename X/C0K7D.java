package X;

import com.bytedance.scene.Scene;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0K7D, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0K7D extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "body", required = true)
    Map<String, Object> getBody();

    @XBridgeParamField(isGetter = true, keyPath = "conversationID", required = true)
    String getConversationID();

    @XBridgeParamField(isGetter = true, keyPath = Scene.SCENE_SERVICE, required = true)
    String getScene();

    @XBridgeParamField(isGetter = true, keyPath = "isSyncData", required = false)
    Boolean isSyncData();
}
