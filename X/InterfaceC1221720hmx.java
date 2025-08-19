package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0hmx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1221720hmx extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "awemeList", nestedClassType = InterfaceC1221730hmy.class, required = false)
    List<InterfaceC1221730hmy> getAwemeList();

    @XBridgeParamField(isGetter = true, keyPath = "cacheKey", required = false)
    String getCacheKey();

    @XBridgeParamField(isGetter = true, keyPath = "containerId", required = false)
    String getContainerId();

    @XBridgeParamField(isGetter = true, keyPath = "syncType", required = false)
    Number getSyncType();
}
