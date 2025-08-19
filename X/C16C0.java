package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.16C0, reason: invalid class name */
/* loaded from: classes38.dex */
public interface C16C0 extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "actionText", required = false)
    String getActionText();

    @XBridgeParamField(isGetter = true, keyPath = "cancelText", required = false)
    String getCancelText();

    @XBridgeParamField(isGetter = true, keyPath = "dialogStyle", required = false)
    Number getDialogStyle();

    @XBridgeParamField(isGetter = true, keyPath = "showServiceInAppAlert", required = false)
    Boolean getShowServiceInAppAlert();

    @XBridgeParamField(isGetter = true, keyPath = "subtitle", required = false)
    String getSubtitle();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_TITLE, required = false)
    String getTitle();
}
