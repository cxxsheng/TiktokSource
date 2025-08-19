package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;

/* renamed from: X.0KRK, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KRK extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "key", required = true)
    String getKey();

    @XBridgeParamField(isGetter = true, keyPath = "value", required = true)
    String getValue();
}
