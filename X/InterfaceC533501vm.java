package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import java.util.List;
import java.util.Map;

/* renamed from: X.01vm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC533501vm extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "action", required = false)
    String getAction();

    @XBridgeParamField(isGetter = true, keyPath = "events", primitiveClassType = String.class, required = false)
    List<String> getEvents();

    @XBridgeParamField(isGetter = true, keyPath = "params", required = false)
    Map<String, Object> getParams();

    @XBridgeParamField(isGetter = true, keyPath = "property", required = false)
    String getProperty();

    @XBridgeParamField(isGetter = true, keyPath = "service", required = false)
    String getService();
}
