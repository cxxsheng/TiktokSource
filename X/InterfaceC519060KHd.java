package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0KHd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC519060KHd extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "isMute", required = true)
    Boolean isMute();

    @XBridgeParamField(isGetter = false, keyPath = "isMute", required = true)
    void setMute(Boolean bool);
}
