package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.0KJN, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KJN extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "reactId", required = true)
    String getReactId();

    @XBridgeParamField(isGetter = true, keyPath = "respInstances", nestedClassType = InterfaceC521070KOw.class, required = true)
    List<InterfaceC521070KOw> getRespInstances();

    @XBridgeParamField(isGetter = true, keyPath = "useOrigin", required = false)
    Boolean getUseOrigin();

    @XBridgeParamField(isGetter = false, keyPath = "reactId", required = true)
    void setReactId(String str);

    @XBridgeParamField(isGetter = false, keyPath = "respInstances", nestedClassType = InterfaceC521070KOw.class, required = true)
    void setRespInstances(List<? extends InterfaceC521070KOw> list);

    @XBridgeParamField(isGetter = false, keyPath = "useOrigin", required = false)
    void setUseOrigin(Boolean bool);
}
