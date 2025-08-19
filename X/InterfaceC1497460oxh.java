package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0oxh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1497460oxh extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "prefetchTag", required = true)
    String getPrefetchTag();

    @XBridgeParamField(isGetter = false, keyPath = "prefetchTag", required = true)
    void setPrefetchTag(String str);
}
