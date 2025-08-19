package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import java.util.List;

/* renamed from: X.0ddZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1062140ddZ extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "inputConfig", nestedClassType = InterfaceC1062180ddd.class, required = false)
    InterfaceC1062180ddd getInputConfig();

    @XBridgeParamField(isGetter = true, keyPath = "longPressPanel", primitiveClassType = String.class, required = false)
    List<String> getLongPressPanel();
}
