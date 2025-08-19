package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0orB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1493420orB extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "width", required = false)
    Number getWidth();

    @XBridgeParamField(isGetter = false, keyPath = "width", required = false)
    void setWidth(Number number);
}
