package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.scene.Scene;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0cKi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1012010cKi extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "lastSelectTimestamp", required = false)
    Number getLastSelectTimestamp();

    @XBridgeParamField(isGetter = true, keyPath = "poiIDs", primitiveClassType = String.class, required = false)
    List<String> getPoiIDs();

    @XBridgeParamField(isGetter = true, keyPath = Scene.SCENE_SERVICE, required = true)
    String getScene();

    @XBridgeParamField(isGetter = true, keyPath = "isDislike", required = false)
    Boolean isDislike();

    @XBridgeParamField(isGetter = true, keyPath = "isSkip", required = false)
    Boolean isSkip();
}
