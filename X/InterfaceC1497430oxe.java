package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0oxe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1497430oxe extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "currentServerTime", required = true)
    Number getCurrentServerTime();

    @XBridgeParamField(isGetter = true, keyPath = "currentServerTimeMills", required = true)
    Number getCurrentServerTimeMills();

    @XBridgeParamField(isGetter = false, keyPath = "currentServerTime", required = true)
    void setCurrentServerTime(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "currentServerTimeMills", required = true)
    void setCurrentServerTimeMills(Number number);
}
