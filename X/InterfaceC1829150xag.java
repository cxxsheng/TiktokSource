package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0xag, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1829150xag extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "checkCode", required = true)
    Number getCheckCode();

    @XBridgeParamField(isGetter = true, keyPath = "checkMsg", required = false)
    String getCheckMsg();

    @XBridgeParamField(isGetter = false, keyPath = "checkCode", required = true)
    void setCheckCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "checkMsg", required = false)
    void setCheckMsg(String str);
}
