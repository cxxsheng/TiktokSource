package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0hWu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1211770hWu extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "detail", required = false)
    String getDetail();

    @XBridgeParamField(isGetter = false, keyPath = "detail", required = false)
    void setDetail(String str);
}
