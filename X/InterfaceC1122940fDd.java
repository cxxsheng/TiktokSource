package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0fDd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1122940fDd extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "api_data", required = true)
    String getApiData();

    @XBridgeParamField(isGetter = true, keyPath = "block_id", required = true)
    String getBlockId();
}
