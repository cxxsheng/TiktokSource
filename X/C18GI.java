package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.18GI, reason: invalid class name */
/* loaded from: classes40.dex */
public interface C18GI extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "botUserId", required = true)
    String getBotUserId();

    @XBridgeParamField(isGetter = true, keyPath = "conId", required = true)
    String getConId();

    @XBridgeParamField(isGetter = true, keyPath = "conShortId", required = true)
    String getConShortId();

    @XBridgeParamField(isGetter = true, keyPath = "containerIDs", primitiveClassType = String.class, required = true)
    List<String> getContainerIDs();
}
