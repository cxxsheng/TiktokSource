package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0Kb3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC524620Kb3 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "extraData", required = true)
    Map<String, Object> getExtraData();

    @XBridgeParamField(isGetter = true, keyPath = "time", required = true)
    Number getTime();
}
