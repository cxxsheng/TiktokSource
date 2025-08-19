package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0kOa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public interface InterfaceC1321930kOa extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "pre_page", required = false)
    String getPrePage();

    @XBridgeParamField(isGetter = true, keyPath = "timingCloseTotalTime", required = true)
    Number getTimingCloseTotalTime();

    @XBridgeParamField(isGetter = true, keyPath = "timingCloseType", required = true)
    Number getTimingCloseType();
}
