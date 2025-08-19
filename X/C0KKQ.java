package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0KKQ, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KKQ extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "enterFrom", required = false)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "shootWay", required = true)
    String getShootWay();
}
