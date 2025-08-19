package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0cER, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1008120cER extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "action", required = true)
    String getAction();

    @XBridgeParamField(isGetter = true, keyPath = "cold_limit", required = false)
    Boolean getColdLimit();

    @XBridgeParamField(isGetter = true, keyPath = "page_type", required = true)
    String getPageType();

    @XBridgeParamField(isGetter = true, keyPath = "ui_component_id", required = true)
    String getUiComponentId();

    @XBridgeParamField(isGetter = true, keyPath = "ui_component_type", required = true)
    String getUiComponentType();
}
