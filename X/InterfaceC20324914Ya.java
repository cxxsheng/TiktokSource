package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.14Ya, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public interface InterfaceC20324914Ya extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "drop3", required = false)
    Number getDrop3();

    @XBridgeParamField(isGetter = true, keyPath = "drop7", required = false)
    Number getDrop7();

    @XBridgeParamField(isGetter = true, keyPath = "dropMax", required = false)
    Number getDropMax();

    @XBridgeParamField(isGetter = true, keyPath = "fpsTime", required = false)
    Number getFpsTime();

    @XBridgeParamField(isGetter = true, keyPath = "fpsTimeEnd", required = false)
    Number getFpsTimeEnd();

    @XBridgeParamField(isGetter = true, keyPath = "fpsTimeStart", required = false)
    Number getFpsTimeStart();

    @XBridgeParamField(isGetter = true, keyPath = "lostRate", required = false)
    Number getLostRate();

    @XBridgeParamField(isGetter = false, keyPath = "drop3", required = false)
    void setDrop3(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "drop7", required = false)
    void setDrop7(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "dropMax", required = false)
    void setDropMax(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "fpsTime", required = false)
    void setFpsTime(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "fpsTimeEnd", required = false)
    void setFpsTimeEnd(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "fpsTimeStart", required = false)
    void setFpsTimeStart(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "lostRate", required = false)
    void setLostRate(Number number);
}
