package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0hhz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1218640hhz extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "changeKeys", primitiveClassType = String.class, required = true)
    List<String> getChangeKeys();

    @XBridgeParamField(isGetter = true, keyPath = "changeValues", required = true)
    Map<String, Object> getChangeValues();
}
