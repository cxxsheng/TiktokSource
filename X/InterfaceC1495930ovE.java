package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0ovE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1495930ovE extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "success", required = false)
    Number getSuccess();

    @XBridgeParamField(isGetter = false, keyPath = "success", required = false)
    void setSuccess(Number number);
}
