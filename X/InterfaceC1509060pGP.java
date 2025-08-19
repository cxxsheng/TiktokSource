package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0pGP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1509060pGP extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "exist", required = true)
    Boolean getExist();

    @XBridgeParamField(isGetter = true, keyPath = "value", required = true)
    Object getValue();

    @XBridgeParamField(isGetter = false, keyPath = "exist", required = true)
    void setExist(Boolean bool);

    @XBridgeParamField(isGetter = false, keyPath = "value", required = true)
    void setValue(Object obj);
}
