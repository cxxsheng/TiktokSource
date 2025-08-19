package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.14Wq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public interface InterfaceC20321314Wq extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "effective_percentage", required = true)
    Number getEffectivePercentage();

    @XBridgeParamField(isGetter = true, keyPath = "is_checked", required = true)
    Boolean isChecked();

    @XBridgeParamField(isGetter = false, keyPath = "is_checked", required = true)
    void setChecked(Boolean bool);

    @XBridgeParamField(isGetter = false, keyPath = "effective_percentage", required = true)
    void setEffectivePercentage(Number number);
}
