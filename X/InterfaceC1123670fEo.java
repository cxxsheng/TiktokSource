package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0fEo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1123670fEo extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "enter_from", required = true)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "extra_params", required = true)
    String getExtraParams();

    @XBridgeParamField(isGetter = true, keyPath = "show_outsite_push_auth_panel", required = true)
    boolean getShowOutsitePushAuthPanel();

    @XBridgeParamField(isGetter = true, keyPath = "ticket_generate", required = true)
    String getTicketGenerate();
}
