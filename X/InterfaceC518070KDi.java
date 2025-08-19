package X;

import com.bytedance.scene.Scene;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0KDi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC518070KDi extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "reportTypeList", primitiveClassType = String.class, required = true)
    List<String> getReportTypeList();

    @XBridgeParamField(isGetter = true, keyPath = Scene.SCENE_SERVICE, required = true)
    String getScene();

    @XBridgeParamField(isGetter = true, keyPath = "words", primitiveClassType = String.class, required = true)
    List<String> getWords();
}
