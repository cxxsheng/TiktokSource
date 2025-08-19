package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0FV3, reason: invalid class name */
/* loaded from: classes54.dex */
public interface C0FV3 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "enterFrom", required = true)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "mobParams", required = false)
    String getMobParams();

    @XBridgeParamField(isGetter = true, keyPath = "popId", required = true)
    String getPopId();

    @XBridgeParamField(isGetter = true, keyPath = "themeMode", required = false)
    Number getThemeMode();
}
