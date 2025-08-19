package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0cXO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1019870cXO extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "context", required = false)
    Object getContext();

    @XBridgeParamField(isGetter = false, keyPath = "context", required = false)
    void setContext(Object obj);
}
