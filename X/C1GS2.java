package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;

/* renamed from: X.1GS2, reason: invalid class name */
/* loaded from: classes48.dex */
public interface C1GS2 extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "channel", required = true)
    String getChannel();

    @XBridgeParamField(isGetter = true, keyPath = "priority", required = true)
    Number getPriority();

    @XBridgeParamField(isGetter = true, keyPath = "serial", required = true)
    boolean getSerial();
}
