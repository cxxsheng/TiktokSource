package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0kOZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public interface InterfaceC1321920kOZ extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "remainCountdownTime", required = true)
    Number getRemainCountdownTime();

    @XBridgeParamField(isGetter = true, keyPath = "timingClosePreTime", required = false)
    Number getTimingClosePreTime();

    @XBridgeParamField(isGetter = true, keyPath = "timingClosePreType", required = false)
    Number getTimingClosePreType();

    @XBridgeParamField(isGetter = true, keyPath = "timingCloseType", required = false)
    Number getTimingCloseType();

    @XBridgeParamField(isGetter = true, keyPath = "totalCountdownTime", required = true)
    Number getTotalCountdownTime();

    @XBridgeParamField(isGetter = true, keyPath = "isRunning", required = true)
    Boolean isRunning();

    @XBridgeParamField(isGetter = false, keyPath = "remainCountdownTime", required = true)
    void setRemainCountdownTime(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "isRunning", required = true)
    void setRunning(Boolean bool);

    @XBridgeParamField(isGetter = false, keyPath = "timingClosePreTime", required = false)
    void setTimingClosePreTime(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "timingClosePreType", required = false)
    void setTimingClosePreType(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "timingCloseType", required = false)
    void setTimingCloseType(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "totalCountdownTime", required = true)
    void setTotalCountdownTime(Number number);
}
