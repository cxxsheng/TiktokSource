package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0p8U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1504150p8U extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "icon", required = true)
    String getIcon();

    @XBridgeParamField(isGetter = true, keyPath = "id", required = true)
    String getId();

    @XBridgeParamField(isGetter = true, keyPath = "middlePageUrl", required = true)
    String getMiddlePageUrl();

    @XBridgeParamField(isGetter = true, keyPath = "name", required = true)
    String getName();

    @XBridgeParamField(isGetter = true, keyPath = "pacifyDialogConfig", nestedClassType = InterfaceC1504190p8Y.class, required = false)
    InterfaceC1504190p8Y getPacifyDialogConfig();

    @XBridgeParamField(isGetter = true, keyPath = "schema", required = true)
    String getSchema();
}
