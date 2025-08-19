package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0KHK, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KHK extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "data", nestedClassType = C0KHJ.class, required = true)
    List<C0KHJ> getData();
}
