package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.0VaD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public interface InterfaceC804380VaD extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "verifyDecision", required = true)
    Map<String, Object> getVerifyDecision();

    @XBridgeParamField(isGetter = false, keyPath = "verifyDecision", required = true)
    void setVerifyDecision(Map<String, ? extends Object> map);
}
