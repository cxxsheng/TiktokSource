package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0KOS, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KOS extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "instances", nestedClassType = C0KOR.class, required = true)
    List<C0KOR> getInstances();
}
