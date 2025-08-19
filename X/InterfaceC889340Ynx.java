package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0Ynx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public interface InterfaceC889340Ynx extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "is_digg", required = true)
    Number is_digg();

    @XBridgeParamField(isGetter = false, keyPath = "is_digg", required = true)
    void set_digg(Number number);
}
