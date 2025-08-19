package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0f7o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1119330f7o extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "canShow", required = true)
    Boolean getCanShow();

    @XBridgeParamField(isGetter = false, keyPath = "canShow", required = true)
    void setCanShow(Boolean bool);
}
