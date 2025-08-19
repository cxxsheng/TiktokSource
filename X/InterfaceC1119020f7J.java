package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0f7J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1119020f7J extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "enterFrom", required = false)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "guideStyleType", required = true)
    String getGuideStyleType();

    @XBridgeParamField(isGetter = true, keyPath = "passControlLevel", required = false)
    String getPassControlLevel();

    @XBridgeParamField(isGetter = true, keyPath = "sceneName", required = true)
    String getSceneName();
}
