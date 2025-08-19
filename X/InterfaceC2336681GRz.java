package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;

/* renamed from: X.1GRz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public interface InterfaceC2336681GRz extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "enableMemory", required = true)
    boolean getEnableMemory();

    @XBridgeParamField(isGetter = true, keyPath = "expire", required = true)
    Number getExpire();

    @XBridgeParamField(isGetter = true, keyPath = "memoryPriority", required = true)
    String getMemoryPriority();

    @XBridgeParamField(isGetter = true, keyPath = "priority", required = true)
    Number getPriority();

    @XBridgeParamField(isGetter = true, keyPath = "serial", required = true)
    boolean getSerial();

    @XBridgeParamField(isGetter = true, keyPath = "url", required = true)
    String getUrl();
}
