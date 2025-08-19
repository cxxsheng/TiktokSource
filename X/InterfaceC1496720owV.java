package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeIntEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0owV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1496720owV extends XBaseResultModel {
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "code", required = true)
    @XBridgeIntEnum(option = {1, 0, -1, -2})
    Number getCode();

    @XBridgeParamField(isGetter = true, keyPath = "is_new_style", required = true)
    Boolean isNewStyle();

    @XBridgeParamField(isEnum = true, isGetter = false, keyPath = "code", required = true)
    @XBridgeIntEnum(option = {1, 0, -1, -2})
    void setCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "is_new_style", required = true)
    void setNewStyle(Boolean bool);
}
