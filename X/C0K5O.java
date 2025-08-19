package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0K5O, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0K5O extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "data", nestedClassType = C0K5W.class, required = true)
    List<C0K5W> getData();
}
