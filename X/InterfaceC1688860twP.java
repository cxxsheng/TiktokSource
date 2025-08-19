package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0twP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public interface InterfaceC1688860twP extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "startEnter", required = true)
    Boolean getStartEnter();

    @XBridgeParamField(isGetter = false, keyPath = "startEnter", required = true)
    void setStartEnter(Boolean bool);
}
