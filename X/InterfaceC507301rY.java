package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.01rY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC507301rY extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "route", required = true)
    Number getRoute();

    @XBridgeParamField(isGetter = false, keyPath = "route", required = true)
    void setRoute(Number number);
}
