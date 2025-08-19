package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0fXO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1135190fXO extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "remainingGoldCoinNum", required = true)
    Number getRemainingGoldCoinNum();

    @XBridgeParamField(isGetter = true, keyPath = "taskScene", required = true)
    String getTaskScene();
}
