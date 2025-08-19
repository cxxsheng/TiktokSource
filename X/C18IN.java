package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.scene.Scene;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.18IN, reason: invalid class name */
/* loaded from: classes40.dex */
public interface C18IN extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "certAppId", required = false)
    String getCertAppId();

    @XBridgeParamField(isGetter = true, keyPath = "flow", required = true)
    String getFlow();

    @XBridgeParamField(isGetter = true, keyPath = "h5QueryParams", required = false)
    Map<String, Object> getH5QueryParams();

    @XBridgeParamField(isGetter = true, keyPath = "identityCode", required = false)
    String getIdentityCode();

    @XBridgeParamField(isGetter = true, keyPath = "identityName", required = false)
    String getIdentityName();

    @XBridgeParamField(isGetter = true, keyPath = "mode", required = true)
    Number getMode();

    @XBridgeParamField(isGetter = true, keyPath = Scene.SCENE_SERVICE, required = true)
    String getScene();

    @XBridgeParamField(isGetter = true, keyPath = "ticket", required = false)
    String getTicket();
}
