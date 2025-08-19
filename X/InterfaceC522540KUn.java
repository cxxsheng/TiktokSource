package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0KUn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC522540KUn extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "category", required = true)
    String getCategory();

    @XBridgeParamField(isGetter = true, keyPath = "extraParameters", required = true)
    Object getExtraParameters();

    @XBridgeParamField(isGetter = true, keyPath = "panel", required = true)
    String getPanel();
}
