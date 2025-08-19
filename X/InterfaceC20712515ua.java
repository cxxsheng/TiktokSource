package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.15ua, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public interface InterfaceC20712515ua extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "button", required = true)
    String getButton();

    @XBridgeParamField(isGetter = true, keyPath = "code", required = true)
    Number getCode();

    @XBridgeParamField(isGetter = true, keyPath = "data", nestedClassType = InterfaceC20711915uU.class, required = false)
    InterfaceC20711915uU getData();

    @XBridgeParamField(isGetter = false, keyPath = "button", required = true)
    void setButton(String str);

    @XBridgeParamField(isGetter = false, keyPath = "code", required = true)
    void setCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "data", nestedClassType = InterfaceC20711915uU.class, required = false)
    void setData(InterfaceC20711915uU interfaceC20711915uU);
}
