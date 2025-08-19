package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.020i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC5605020i extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "animated", required = false)
    Boolean getAnimated();

    @XBridgeParamField(isGetter = true, keyPath = "index", required = true)
    Number getIndex();
}
