package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0hqT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1223900hqT extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "screenshot", required = true)
    String getScreenshot();

    @XBridgeParamField(isGetter = false, keyPath = "screenshot", required = true)
    void setScreenshot(String str);
}
