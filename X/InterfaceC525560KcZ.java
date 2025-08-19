package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0KcZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC525560KcZ extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "data", required = true)
    Object getData();

    @XBridgeParamField(isGetter = false, keyPath = "data", required = true)
    void setData(Object obj);
}
