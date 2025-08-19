package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0f7e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1119230f7e extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "countDownTime", required = true)
    Number getCountDownTime();

    @XBridgeParamField(isGetter = false, keyPath = "countDownTime", required = true)
    void setCountDownTime(Number number);
}
