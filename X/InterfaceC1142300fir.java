package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0fir, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1142300fir extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "life_scene", required = true)
    String getLifeScene();

    @XBridgeParamField(isGetter = true, keyPath = "life_state", required = true)
    Number getLifeState();
}
