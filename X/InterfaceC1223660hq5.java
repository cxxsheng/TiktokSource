package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0hq5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1223660hq5 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "awemeId", required = true)
    String getAwemeId();

    @XBridgeParamField(isGetter = true, keyPath = "errorMsg", required = false)
    String getErrorMsg();

    @XBridgeParamField(isGetter = true, keyPath = "inspireNum", required = false)
    Number getInspireNum();

    @XBridgeParamField(isGetter = true, keyPath = "status", required = true)
    Number getStatus();
}
