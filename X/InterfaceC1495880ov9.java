package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0ov9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1495880ov9 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "success", required = false)
    Number getSuccess();

    @XBridgeParamField(isGetter = false, keyPath = "success", required = false)
    void setSuccess(Number number);
}
