package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.16Bt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public interface InterfaceC20776616Bt extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "authRequestAlertConfig", nestedClassType = InterfaceC20777216Bz.class, required = false)
    InterfaceC20777216Bz getAuthRequestAlertConfig();

    @XBridgeParamField(isGetter = true, keyPath = "authRequestBottomBarConfig", nestedClassType = C16C1.class, required = false)
    C16C1 getAuthRequestBottomBarConfig();

    @XBridgeParamField(isGetter = true, keyPath = "bid", required = false)
    String getBid();

    @XBridgeParamField(isGetter = true, keyPath = "containerID", required = false)
    String getContainerID();

    @XBridgeParamField(isGetter = true, keyPath = "dialogStyle", required = false)
    Number getDialogStyle();

    @XBridgeParamField(isGetter = true, keyPath = "enterFrom", required = true)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "extraReportParams", required = false)
    String getExtraReportParams();

    @XBridgeParamField(isGetter = true, keyPath = "ignoreAlertInterval", required = false)
    Boolean getIgnoreAlertInterval();

    @XBridgeParamField(isGetter = true, keyPath = "serviceRequestAlertConfig", nestedClassType = C16C0.class, required = false)
    C16C0 getServiceRequestAlertConfig();
}
