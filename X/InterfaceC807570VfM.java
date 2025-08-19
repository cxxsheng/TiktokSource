package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0VfM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public interface InterfaceC807570VfM extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "from", required = false)
    Number getFrom();

    @XBridgeParamField(isGetter = true, keyPath = "result", required = true)
    String getResult();

    @XBridgeParamField(isGetter = true, keyPath = "status", required = true)
    Number getStatus();

    @XBridgeParamField(isGetter = false, keyPath = "from", required = false)
    void setFrom(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "result", required = true)
    void setResult(String str);

    @XBridgeParamField(isGetter = false, keyPath = "status", required = true)
    void setStatus(Number number);
}
