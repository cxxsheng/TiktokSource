package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeStringEnum;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;

/* renamed from: X.0p9h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1504900p9h extends XBaseModel {
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "authType", required = true)
    @XBridgeStringEnum(option = {"private", "protected", "public", "secure"})
    String getAuthType();

    @XBridgeParamField(isEnum = true, isGetter = false, keyPath = "authType", required = true)
    @XBridgeStringEnum(option = {"private", "protected", "public", "secure"})
    void setAuthType(String str);
}
