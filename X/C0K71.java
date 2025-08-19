package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0K71, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0K71 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "sceneType", required = true)
    String getSceneType();

    @XBridgeParamField(isGetter = true, keyPath = "targetIndex", required = false)
    Number getTargetIndex();
}
