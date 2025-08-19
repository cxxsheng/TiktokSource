package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.0gjz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1181440gjz extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "tabs", nestedClassType = InterfaceC1181450gk0.class, required = true)
    List<InterfaceC1181450gk0> getTabs();

    @XBridgeParamField(isGetter = false, keyPath = "tabs", nestedClassType = InterfaceC1181450gk0.class, required = true)
    void setTabs(List<? extends InterfaceC1181450gk0> list);
}
