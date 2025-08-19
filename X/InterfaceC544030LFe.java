package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0LFe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC544030LFe extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "appId", required = false)
    String getAppId();

    @XBridgeParamField(isGetter = true, keyPath = "appTitle", required = false)
    String getAppTitle();

    @XBridgeParamField(isGetter = true, keyPath = "appUrl", required = false)
    String getAppUrl();

    @XBridgeParamField(isGetter = true, keyPath = "desc", required = false)
    String getDesc();

    @XBridgeParamField(isGetter = true, keyPath = "thirdAppSchema", required = false)
    String getThirdAppSchema();
}
