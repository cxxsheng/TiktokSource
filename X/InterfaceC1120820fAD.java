package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0fAD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1120820fAD extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "taskKey", required = true)
    String getTaskKey();

    @XBridgeParamField(isGetter = true, keyPath = "isWidgetInstalled", required = true)
    Boolean isWidgetInstalled();

    @XBridgeParamField(isGetter = false, keyPath = "taskKey", required = true)
    void setTaskKey(String str);

    @XBridgeParamField(isGetter = false, keyPath = "isWidgetInstalled", required = true)
    void setWidgetInstalled(Boolean bool);
}
