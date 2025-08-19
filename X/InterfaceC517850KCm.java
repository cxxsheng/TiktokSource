package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.0KCm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC517850KCm extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "keys", primitiveClassType = String.class, required = false)
    List<String> getKeys();

    @XBridgeParamField(isGetter = true, keyPath = "status", required = false)
    String getStatus();

    @XBridgeParamField(isGetter = false, keyPath = "keys", primitiveClassType = String.class, required = false)
    void setKeys(List<String> list);

    @XBridgeParamField(isGetter = false, keyPath = "status", required = false)
    void setStatus(String str);
}
