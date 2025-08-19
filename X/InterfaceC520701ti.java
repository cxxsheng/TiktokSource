package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.01ti, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC520701ti extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "animated", required = false)
    Boolean getAnimated();

    @XBridgeParamField(isGetter = true, keyPath = "containerID", required = false)
    String getContainerID();

    @XBridgeParamField(isGetter = true, keyPath = "containerIDs", primitiveClassType = String.class, required = false)
    List<String> getContainerIDs();
}
