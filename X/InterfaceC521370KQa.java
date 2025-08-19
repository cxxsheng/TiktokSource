package X;

import com.bytedance.scene.Scene;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeStringEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0KQa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC521370KQa extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "conId", required = true)
    String getConId();

    @XBridgeParamField(isGetter = true, keyPath = "conShortId", required = true)
    String getConShortId();

    @XBridgeParamField(isGetter = true, keyPath = "messageRange", required = true)
    String getMessageRange();

    @XBridgeParamField(isGetter = true, keyPath = "needGenArchive", required = true)
    boolean getNeedGenArchive();

    @XBridgeParamField(isGetter = true, keyPath = "needGenTopic", required = true)
    boolean getNeedGenTopic();

    @XBridgeStringEnum(option = {"memory"})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = Scene.SCENE_SERVICE, required = true)
    String getScene();
}
