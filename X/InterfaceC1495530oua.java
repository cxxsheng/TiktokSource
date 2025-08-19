package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0oua, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1495530oua extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "enterFrom", required = true)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "extraParams", required = true)
    String getExtraParams();

    @XBridgeParamField(isGetter = true, keyPath = "showPushPanel", required = true)
    boolean getShowPushPanel();

    @XBridgeParamField(isGetter = true, keyPath = "ticketGenerate", required = true)
    String getTicketGenerate();
}
