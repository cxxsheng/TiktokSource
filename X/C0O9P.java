package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.0O9P, reason: invalid class name */
/* loaded from: classes7.dex */
public interface C0O9P extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "couponData", required = true)
    Map<String, Object> getCouponData();

    @XBridgeParamField(isGetter = false, keyPath = "couponData", required = true)
    void setCouponData(Map<String, ? extends Object> map);
}
