package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0pG5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1508860pG5 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "domain", required = true)
    String getDomain();

    @XBridgeParamField(isGetter = true, keyPath = "onlyDiff", required = false)
    Boolean getOnlyDiff();
}
