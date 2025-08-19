package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0gqH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1185340gqH extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "searchScene", required = false)
    String getSearchScene();

    @XBridgeParamField(isGetter = true, keyPath = "timestamp", required = true)
    Number getTimestamp();
}
