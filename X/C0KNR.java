package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0KNR, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KNR extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "imageID", required = false)
    String getImageID();

    @XBridgeParamField(isGetter = true, keyPath = "imageIndex", required = false)
    Number getImageIndex();

    @XBridgeParamField(isGetter = true, keyPath = "useOpenCreation", required = false)
    Boolean getUseOpenCreation();
}
