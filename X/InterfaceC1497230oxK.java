package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0oxK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1497230oxK extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "isDBCorrupted", required = true)
    Boolean isDBCorrupted();

    @XBridgeParamField(isGetter = false, keyPath = "isDBCorrupted", required = true)
    void setDBCorrupted(Boolean bool);
}
