package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeIntEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0KCc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC517750KCc extends XBaseResultModel {
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "code", required = true)
    @XBridgeIntEnum(option = {1, 0, -1, -2})
    Number getCode();

    @XBridgeParamField(isGetter = true, keyPath = "remaining_seconds", required = true)
    Number getRemainingSeconds();

    @XBridgeParamField(isEnum = true, isGetter = false, keyPath = "code", required = true)
    @XBridgeIntEnum(option = {1, 0, -1, -2})
    void setCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "remaining_seconds", required = true)
    void setRemainingSeconds(Number number);
}
