package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeStringEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0K8t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC516880K8t extends XBaseParamModel {
    @XBridgeStringEnum(option = {"search_history", "search_suggest"})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "enter_method", required = true)
    String getEnterMethod();

    @XBridgeParamField(isGetter = true, keyPath = "text", required = true)
    String getText();
}
