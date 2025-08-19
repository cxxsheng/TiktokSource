package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0f9j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1120520f9j extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "eventEnterFrom", required = false)
    String getEventEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "triggerEnterFrom", required = false)
    String getTriggerEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "widgetName", required = true)
    String getWidgetName();
}
