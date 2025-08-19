package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.18Mp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public interface InterfaceC21314418Mp extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "action", required = true)
    String getAction();

    @XBridgeParamField(isGetter = false, keyPath = "action", required = true)
    void setAction(String str);
}
