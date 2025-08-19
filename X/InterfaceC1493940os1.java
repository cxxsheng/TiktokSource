package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0os1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1493940os1 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "containerID", required = true)
    String getContainerID();

    @XBridgeParamField(isGetter = false, keyPath = "containerID", required = true)
    void setContainerID(String str);
}
