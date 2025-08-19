package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.16C2, reason: invalid class name */
/* loaded from: classes38.dex */
public interface C16C2 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "allow", required = true)
    Boolean getAllow();

    @XBridgeParamField(isGetter = true, keyPath = "error", nestedClassType = C16C3.class, required = false)
    C16C3 getError();

    @XBridgeParamField(isGetter = false, keyPath = "allow", required = true)
    void setAllow(Boolean bool);

    @XBridgeParamField(isGetter = false, keyPath = "error", nestedClassType = C16C3.class, required = false)
    void setError(C16C3 c16c3);
}
