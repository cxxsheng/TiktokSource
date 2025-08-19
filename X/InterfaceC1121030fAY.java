package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0fAY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1121030fAY extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "installed", required = true)
    Boolean getInstalled();

    @XBridgeParamField(isGetter = false, keyPath = "installed", required = true)
    void setInstalled(Boolean bool);
}
