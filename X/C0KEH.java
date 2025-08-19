package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0KEH, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KEH extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "types", primitiveClassType = String.class, required = true)
    List<String> getTypes();
}
