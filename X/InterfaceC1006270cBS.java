package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0cBS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1006270cBS extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "enterFrom", required = true)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "page", required = true)
    String getPage();

    @XBridgeParamField(isGetter = true, keyPath = "pageUniqueId", required = true)
    String getPageUniqueId();

    @XBridgeParamField(isGetter = true, keyPath = "state", required = true)
    String getState();
}
