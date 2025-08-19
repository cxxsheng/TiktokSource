package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.18IJ, reason: invalid class name */
/* loaded from: classes40.dex */
public interface C18IJ extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "encrypt", required = true)
    boolean getEncrypt();

    @XBridgeParamField(isGetter = true, keyPath = "srcStr", required = true)
    String getSrcStr();
}
