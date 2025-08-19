package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0fv0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1149830fv0 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "params", required = true)
    Object getParams();

    @XBridgeParamField(isGetter = false, keyPath = "params", required = true)
    void setParams(Object obj);
}
