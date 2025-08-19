package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.16Vt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public interface InterfaceC20828616Vt extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "bottomMargin", required = true)
    Number getBottomMargin();

    @XBridgeParamField(isGetter = false, keyPath = "bottomMargin", required = true)
    void setBottomMargin(Number number);
}
