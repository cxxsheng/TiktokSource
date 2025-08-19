package X;

import com.bytedance.scene.Scene;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0K6h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC516240K6h extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "business", required = true)
    String getBusiness();

    @XBridgeParamField(isGetter = true, keyPath = "list", nestedClassType = InterfaceC516250K6i.class, required = true)
    List<InterfaceC516250K6i> getList();

    @XBridgeParamField(isGetter = true, keyPath = "method", required = true)
    String getMethod();

    @XBridgeParamField(isGetter = true, keyPath = Scene.SCENE_SERVICE, required = true)
    String getScene();
}
