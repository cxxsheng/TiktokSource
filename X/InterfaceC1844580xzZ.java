package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0xzZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1844580xzZ extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "ext", required = false)
    String getExt();

    @XBridgeParamField(isGetter = true, keyPath = "onlyGroup", required = true)
    boolean getOnlyGroup();

    @XBridgeParamField(isGetter = true, keyPath = "sceneType", required = true)
    String getSceneType();

    @XBridgeParamField(isGetter = true, keyPath = "taskTypes", primitiveClassType = String.class, required = true)
    List<String> getTaskTypes();
}
