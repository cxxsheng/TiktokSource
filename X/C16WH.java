package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.16WH, reason: invalid class name */
/* loaded from: classes38.dex */
public interface C16WH extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "success", required = false)
    Boolean getSuccess();

    @XBridgeParamField(isGetter = false, keyPath = "success", required = false)
    void setSuccess(Boolean bool);
}
