package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0p0x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1499480p0x extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "autoJump", required = false)
    Boolean getAutoJump();

    @XBridgeParamField(isGetter = true, keyPath = "avoidLogin", required = false)
    Boolean getAvoidLogin();

    @XBridgeParamField(isGetter = true, keyPath = "cameraOnly", required = false)
    Boolean getCameraOnly();

    @XBridgeParamField(isGetter = true, keyPath = "enableAnalysis", required = false)
    Boolean getEnableAnalysis();

    @XBridgeParamField(isGetter = true, keyPath = "enterFrom", required = true)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "landingTab", required = false)
    String getLandingTab();
}
