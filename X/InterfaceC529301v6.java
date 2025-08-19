package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.01v6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC529301v6 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "result", required = false)
    Map<String, Object> getResult();

    @XBridgeParamField(isGetter = false, keyPath = "result", required = false)
    void setResult(Map<String, ? extends Object> map);
}
