package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.scene.Scene;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0cKn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1012060cKn extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "panelConfig", required = true)
    Map<String, Object> getPanelConfig();

    @XBridgeParamField(isGetter = true, keyPath = Scene.SCENE_SERVICE, required = true)
    String getScene();

    @XBridgeParamField(isGetter = true, keyPath = "shareInfo", nestedClassType = InterfaceC1012150cKw.class, required = true)
    InterfaceC1012150cKw getShareInfo();
}
