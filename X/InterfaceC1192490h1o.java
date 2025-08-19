package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.annotation.XBridgeStringEnum;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0h1o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1192490h1o extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "clientEngineExtra", required = false)
    String getClientEngineExtra();

    @XBridgeParamField(isGetter = true, keyPath = "enterMethod", required = false)
    String getEnterMethod();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "targetTab", required = true)
    @XBridgeStringEnum(option = {"general", "goods"})
    String getTargetTab();

    @XBridgeParamField(isGetter = true, keyPath = "transEventExtra", required = false)
    String getTransEventExtra();
}
