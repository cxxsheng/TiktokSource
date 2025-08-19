package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.0K6y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC516410K6y extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "responseObject", required = false)
    Map<String, Object> getResponseObject();

    @XBridgeParamField(isGetter = false, keyPath = "responseObject", required = false)
    void setResponseObject(Map<String, ? extends Object> map);
}
