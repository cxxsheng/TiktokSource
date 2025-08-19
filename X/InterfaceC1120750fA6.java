package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0fA6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1120750fA6 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "widgetName", required = true)
    String getWidgetName();

    @XBridgeParamField(isGetter = false, keyPath = "widgetName", required = true)
    void setWidgetName(String str);
}
