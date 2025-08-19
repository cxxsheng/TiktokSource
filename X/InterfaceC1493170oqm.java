package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0oqm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1493170oqm extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "bcm", required = true)
    Map<String, Object> getBcm();

    @XBridgeParamField(isGetter = true, keyPath = "clearOldValue", required = false)
    Boolean getClearOldValue();
}
