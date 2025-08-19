package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0Kvt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC537540Kvt extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "key", required = true)
    String getKey();

    @XBridgeParamField(isGetter = true, keyPath = "screenshot", required = false)
    String getScreenshot();

    @XBridgeParamField(isGetter = false, keyPath = "key", required = true)
    void setKey(String str);

    @XBridgeParamField(isGetter = false, keyPath = "screenshot", required = false)
    void setScreenshot(String str);
}
