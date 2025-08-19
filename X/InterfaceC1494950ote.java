package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0ote, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1494950ote extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "result", required = true)
    String getResult();

    @XBridgeParamField(isGetter = false, keyPath = "result", required = true)
    void setResult(String str);
}
