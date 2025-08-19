package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.16VF, reason: invalid class name */
/* loaded from: classes38.dex */
public interface C16VF extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "extraData", required = true)
    Map<String, Object> getExtraData();

    @XBridgeParamField(isGetter = true, keyPath = "nodeTag", required = true)
    String getNodeTag();
}
