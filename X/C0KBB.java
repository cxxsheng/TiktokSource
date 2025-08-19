package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.0KBB, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KBB extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "keys", primitiveClassType = String.class, required = true)
    List<String> getKeys();

    @XBridgeParamField(isGetter = true, keyPath = "version", required = true)
    String getVersion();

    @XBridgeParamField(isGetter = true, keyPath = "isInternal", required = true)
    Boolean isInternal();

    @XBridgeParamField(isGetter = false, keyPath = "isInternal", required = true)
    void setInternal(Boolean bool);

    @XBridgeParamField(isGetter = false, keyPath = "keys", primitiveClassType = String.class, required = true)
    void setKeys(List<String> list);

    @XBridgeParamField(isGetter = false, keyPath = "version", required = true)
    void setVersion(String str);
}
