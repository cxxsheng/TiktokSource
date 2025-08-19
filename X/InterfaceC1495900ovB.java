package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.annotation.XBridgeStringEnum;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.scene.Scene;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0ovB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1495900ovB extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "bizExt", required = false)
    Map<String, Object> getBizExt();

    @XBridgeParamField(isGetter = true, keyPath = "conversationID", required = true)
    String getConversationID();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = Scene.SCENE_SERVICE, required = true)
    @XBridgeStringEnum(option = {"invite", "achieve"})
    String getScene();
}
