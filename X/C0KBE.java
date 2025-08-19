package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.0KBE, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KBE extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "keys", primitiveClassType = String.class, required = true)
    List<String> getKeys();

    @XBridgeParamField(isGetter = false, keyPath = "keys", primitiveClassType = String.class, required = true)
    void setKeys(List<String> list);
}
