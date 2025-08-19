package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;

/* renamed from: X.1GS0, reason: invalid class name */
/* loaded from: classes48.dex */
public interface C1GS0 extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "enableMemory", required = true)
    boolean getEnableMemory();

    @XBridgeParamField(isGetter = true, keyPath = "expire", required = true)
    Number getExpire();

    @XBridgeParamField(isGetter = true, keyPath = "priority", required = true)
    Number getPriority();

    @XBridgeParamField(isGetter = true, keyPath = "serial", required = true)
    boolean getSerial();

    @XBridgeParamField(isGetter = true, keyPath = "url", required = true)
    String getUrl();
}
