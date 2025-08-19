package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeStringEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0cNL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1013640cNL extends XBaseParamModel {
    @XBridgeStringEnum(option = {"remote", "local"})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "directShareType", required = false)
    String getDirectShareType();

    @XBridgeParamField(isGetter = true, keyPath = "localUrl", required = false)
    String getLocalUrl();

    @XBridgeParamField(isGetter = true, keyPath = "remoteUrl", required = false)
    String getRemoteUrl();
}
