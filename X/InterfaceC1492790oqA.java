package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0oqA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1492790oqA extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "askedUid", required = false)
    String getAskedUid();

    @XBridgeParamField(isGetter = true, keyPath = "enterFrom", required = false)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "previousPage", required = false)
    String getPreviousPage();

    @XBridgeParamField(isGetter = true, keyPath = "source", required = true)
    String getSource();
}
