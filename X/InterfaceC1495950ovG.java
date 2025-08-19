package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.annotation.XBridgeStringEnum;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.scene.Scene;

@XBridgeParamModel
/* renamed from: X.0ovG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1495950ovG extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "conversationID", required = true)
    String getConversationID();

    @XBridgeParamField(isGetter = true, keyPath = "conversationShortID", required = true)
    String getConversationShortID();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = Scene.SCENE_SERVICE, required = true)
    @XBridgeStringEnum(option = {"achieve", "invite"})
    String getScene();
}
