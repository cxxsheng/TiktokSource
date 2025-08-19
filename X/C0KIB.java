package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0KIB, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KIB extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_EXTRA, required = true)
    Map<String, Object> getExtra();

    @XBridgeParamField(isGetter = true, keyPath = "includes", primitiveClassType = String.class, required = true)
    List<String> getIncludes();

    @XBridgeParamField(isGetter = true, keyPath = MiPushCommandMessage.KEY_REASON, required = true)
    String getReason();
}
