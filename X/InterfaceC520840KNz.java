package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0KNz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC520840KNz extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "containerID", required = true)
    String getContainerID();

    @XBridgeParamField(isGetter = true, keyPath = "domain", required = false)
    String getDomain();
}
