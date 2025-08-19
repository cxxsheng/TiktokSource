package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.14WL, reason: invalid class name */
/* loaded from: classes37.dex */
public interface C14WL extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "config", nestedClassType = C14WK.class, required = true)
    C14WK getConfig();

    @XBridgeParamField(isGetter = true, keyPath = "imagePathArray", primitiveClassType = String.class, required = true)
    List<String> getImagePathArray();

    @XBridgeParamField(isGetter = true, keyPath = "reactId", required = true)
    String getReactId();
}
