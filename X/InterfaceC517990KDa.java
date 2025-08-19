package X;

import com.bytedance.scene.Scene;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeIntEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0KDa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC517990KDa extends XBaseParamModel {
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "actionType", required = true)
    @XBridgeIntEnum(option = {1, 2, 3, 4, 5})
    Number getActionType();

    @XBridgeParamField(isGetter = true, keyPath = "awemeID", required = true)
    String getAwemeID();

    @XBridgeParamField(isGetter = true, keyPath = "hasShowPanel", required = true)
    boolean getHasShowPanel();

    @XBridgeParamField(isGetter = true, keyPath = Scene.SCENE_SERVICE, required = true)
    String getScene();
}
