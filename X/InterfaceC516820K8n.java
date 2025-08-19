package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeIntEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0K8n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC516820K8n extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "text", required = false)
    String getText();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "type", required = true)
    @XBridgeIntEnum(option = {1, 2})
    Number getType();
}
