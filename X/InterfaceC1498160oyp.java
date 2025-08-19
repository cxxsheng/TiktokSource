package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeIntEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0oyp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1498160oyp extends XBaseResultModel {
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "code", required = true)
    @XBridgeIntEnum(option = {1, 0})
    Number getCode();

    @XBridgeParamField(isGetter = true, keyPath = "value", required = false)
    String getValue();

    @XBridgeParamField(isEnum = true, isGetter = false, keyPath = "code", required = true)
    @XBridgeIntEnum(option = {1, 0})
    void setCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "value", required = false)
    void setValue(String str);
}
