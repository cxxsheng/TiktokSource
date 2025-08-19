package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.01pz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC497601pz extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "current_route", required = true)
    Number getCurrentRoute();

    @XBridgeParamField(isGetter = false, keyPath = "current_route", required = true)
    void setCurrentRoute(Number number);
}
