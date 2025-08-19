package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.02ba, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC663102ba extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "device_id", required = true)
    String getDeviceId();

    @XBridgeParamField(isGetter = false, keyPath = "device_id", required = true)
    void setDeviceId(String str);
}
