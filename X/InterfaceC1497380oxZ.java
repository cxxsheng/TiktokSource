package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0oxZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1497380oxZ extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "agree", required = true)
    Boolean getAgree();

    @XBridgeParamField(isGetter = false, keyPath = "agree", required = true)
    void setAgree(Boolean bool);
}
