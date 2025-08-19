package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0p8t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1504400p8t extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "leftAmount", required = true)
    Number getLeftAmount();

    @XBridgeParamField(isGetter = true, keyPath = "nowAmount", required = true)
    Number getNowAmount();

    @XBridgeParamField(isGetter = true, keyPath = "taskStatus", required = true)
    Number getTaskStatus();

    @XBridgeParamField(isGetter = true, keyPath = "totalReward", required = true)
    Number getTotalReward();
}
