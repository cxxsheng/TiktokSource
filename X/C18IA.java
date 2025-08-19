package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.18IA, reason: invalid class name */
/* loaded from: classes40.dex */
public interface C18IA extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "callID", required = true)
    String getCallID();

    @XBridgeParamField(isGetter = true, keyPath = "imageUrl", required = true)
    String getImageUrl();
}
