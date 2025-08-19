package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0fpS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1146390fpS extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "mark", required = true)
    String getMark();

    @XBridgeParamField(isGetter = true, keyPath = "taskID", required = true)
    String getTaskID();

    @XBridgeParamField(isGetter = true, keyPath = "taskKey", required = true)
    String getTaskKey();

    @XBridgeParamField(isGetter = true, keyPath = "token", required = true)
    String getToken();
}
