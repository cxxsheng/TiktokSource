package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0p1H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1499680p1H extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "fields", required = true)
    Map<String, Object> getFields();

    @XBridgeParamField(isGetter = true, keyPath = "type", required = true)
    String getType();
}
