package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0fmc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1144630fmc extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "currentCityName", required = true)
    String getCurrentCityName();

    @XBridgeParamField(isGetter = false, keyPath = "currentCityName", required = true)
    void setCurrentCityName(String str);
}
