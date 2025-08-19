package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.01ui, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC526901ui extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "result", required = true)
    Map<String, Object> getResult();

    @XBridgeParamField(isGetter = false, keyPath = "result", required = true)
    void setResult(Map<String, ? extends Object> map);
}
