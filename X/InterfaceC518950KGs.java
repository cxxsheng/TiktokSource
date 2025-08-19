package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.0KGs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC518950KGs extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "items", nestedClassType = InterfaceC518970KGu.class, required = true)
    List<InterfaceC518970KGu> getItems();

    @XBridgeParamField(isGetter = false, keyPath = "items", nestedClassType = InterfaceC518970KGu.class, required = true)
    void setItems(List<? extends InterfaceC518970KGu> list);
}
