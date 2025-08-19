package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0fAP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1120940fAP extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "pos_x", required = false)
    Number getPosX();

    @XBridgeParamField(isGetter = true, keyPath = "pos_y", required = false)
    Number getPosY();

    @XBridgeParamField(isGetter = false, keyPath = "pos_x", required = false)
    void setPosX(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "pos_y", required = false)
    void setPosY(Number number);
}
