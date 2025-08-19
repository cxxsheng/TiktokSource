package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0Vbk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public interface InterfaceC805330Vbk extends XBaseParamModel {
    @XBridgeParamField(keyPath = "eventName", required = true)
    String getEventName();

    @XBridgeParamField(keyPath = "params", required = true)
    Map<String, Object> getParams();
}
