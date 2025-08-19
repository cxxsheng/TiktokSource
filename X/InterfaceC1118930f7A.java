package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.0f7A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1118930f7A extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "installResult", required = true)
    Map<String, Object> getInstallResult();

    @XBridgeParamField(isGetter = false, keyPath = "installResult", required = true)
    void setInstallResult(Map<String, ? extends Object> map);
}
