package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;

/* renamed from: X.16C1, reason: invalid class name */
/* loaded from: classes38.dex */
public interface C16C1 extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "actionText", required = false)
    String getActionText();

    @XBridgeParamField(isGetter = true, keyPath = "bottomOffset", required = false)
    Number getBottomOffset();

    @XBridgeParamField(isGetter = true, keyPath = "contentText", required = false)
    String getContentText();

    @XBridgeParamField(isGetter = true, keyPath = "dismissTime", required = false)
    Number getDismissTime();
}
