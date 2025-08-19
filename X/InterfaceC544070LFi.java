package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0LFi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC544070LFi extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "openid", required = true)
    String getOpenid();

    @XBridgeParamField(isGetter = true, keyPath = "start", required = false)
    Number getStart();
}
