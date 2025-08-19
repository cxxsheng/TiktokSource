package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0hpy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1223590hpy extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "height", required = false)
    Number getHeight();

    @XBridgeParamField(isGetter = true, keyPath = "visible", required = false)
    Boolean getVisible();

    @XBridgeParamField(isGetter = true, keyPath = "width", required = false)
    Number getWidth();
}
