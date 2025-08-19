package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0L2D, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0L2D extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "success", required = true)
    Number getSuccess();

    @XBridgeParamField(isGetter = false, keyPath = "success", required = true)
    void setSuccess(Number number);
}
