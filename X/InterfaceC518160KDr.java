package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0KDr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC518160KDr extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "cycle", required = false)
    String getCycle();

    @XBridgeParamField(isGetter = true, keyPath = "remain_progress", required = false)
    Number getRemainProgress();

    @XBridgeParamField(isGetter = false, keyPath = "cycle", required = false)
    void setCycle(String str);

    @XBridgeParamField(isGetter = false, keyPath = "remain_progress", required = false)
    void setRemainProgress(Number number);
}
