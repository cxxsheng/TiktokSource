package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0KGK, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KGK extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "closeRecommend", required = true)
    Boolean getCloseRecommend();

    @XBridgeParamField(isGetter = false, keyPath = "closeRecommend", required = true)
    void setCloseRecommend(Boolean bool);
}
