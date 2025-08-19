package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0fpT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1146400fpT extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "currentTaskTime", required = true)
    Number getCurrentTaskTime();

    @XBridgeParamField(isGetter = true, keyPath = "taskCompleted", required = true)
    Boolean getTaskCompleted();

    @XBridgeParamField(isGetter = false, keyPath = "currentTaskTime", required = true)
    void setCurrentTaskTime(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "taskCompleted", required = true)
    void setTaskCompleted(Boolean bool);
}
