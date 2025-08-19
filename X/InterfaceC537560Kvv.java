package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0Kvv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC537560Kvv extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "key", required = false)
    String getKey();

    @XBridgeParamField(isGetter = true, keyPath = "type", required = true)
    Number getType();
}
