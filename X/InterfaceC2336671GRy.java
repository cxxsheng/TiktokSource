package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import java.util.List;

/* renamed from: X.1GRy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public interface InterfaceC2336671GRy extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "enableMemory", required = true)
    boolean getEnableMemory();

    @XBridgeParamField(isGetter = true, keyPath = "expire", required = true)
    Number getExpire();

    @XBridgeParamField(isGetter = true, keyPath = "h265", required = true)
    boolean getH265();

    @XBridgeParamField(isGetter = true, keyPath = "id", required = true)
    String getId();

    @XBridgeParamField(isGetter = true, keyPath = "priority", required = true)
    Number getPriority();

    @XBridgeParamField(isGetter = true, keyPath = "serial", required = true)
    boolean getSerial();

    @XBridgeParamField(isGetter = true, keyPath = "uri", required = true)
    String getUri();

    @XBridgeParamField(isGetter = true, keyPath = "url", primitiveClassType = String.class, required = true)
    List<String> getUrl();
}
