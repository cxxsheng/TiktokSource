package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.0KIO, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KIO extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "unReadData", required = true)
    Map<String, Object> getUnReadData();

    @XBridgeParamField(isGetter = false, keyPath = "unReadData", required = true)
    void setUnReadData(Map<String, ? extends Object> map);
}
