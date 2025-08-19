package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.16CD, reason: invalid class name */
/* loaded from: classes38.dex */
public interface C16CD extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "custom_style", nestedClassType = C16CA.class, required = false)
    C16CA getCustom_style();
}
