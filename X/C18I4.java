package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.scene.Scene;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.18I4, reason: invalid class name */
/* loaded from: classes40.dex */
public interface C18I4 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "base64data", primitiveClassType = String.class, required = true)
    List<String> getBase64data();

    @XBridgeParamField(isGetter = true, keyPath = "conversationShortId", required = false)
    String getConversationShortId();

    @XBridgeParamField(isGetter = true, keyPath = "keys", primitiveClassType = String.class, required = false)
    List<String> getKeys();

    @XBridgeParamField(isGetter = true, keyPath = "needUpload", required = true)
    boolean getNeedUpload();

    @XBridgeParamField(isGetter = true, keyPath = "petId", required = false)
    Number getPetId();

    @XBridgeParamField(isGetter = true, keyPath = "requestParams", required = false)
    Map<String, Object> getRequestParams();

    @XBridgeParamField(isGetter = true, keyPath = Scene.SCENE_SERVICE, required = true)
    String getScene();

    @XBridgeParamField(isGetter = true, keyPath = "version", required = false)
    String getVersion();
}
