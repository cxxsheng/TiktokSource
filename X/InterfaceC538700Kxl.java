package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.scene.Scene;

@XBridgeParamModel
/* renamed from: X.0Kxl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC538700Kxl extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "enter_from", required = false)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "enter_method", required = false)
    String getEnterMethod();

    @XBridgeParamField(isGetter = true, keyPath = Scene.SCENE_SERVICE, required = false)
    String getScene();
}
