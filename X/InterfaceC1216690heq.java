package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0heq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1216690heq extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "businessId", required = true)
    String getBusinessId();

    @XBridgeParamField(isGetter = true, keyPath = "categoryName", required = true)
    String getCategoryName();

    @XBridgeParamField(isGetter = true, keyPath = "fromGroupId", required = true)
    String getFromGroupId();

    @XBridgeParamField(isGetter = true, keyPath = "pd", required = true)
    String getPd();

    @XBridgeParamField(isGetter = true, keyPath = "penetrateParams", required = false)
    String getPenetrateParams();

    @XBridgeParamField(isGetter = true, keyPath = "query", required = true)
    String getQuery();

    @XBridgeParamField(isGetter = true, keyPath = "searchPosition", required = true)
    String getSearchPosition();

    @XBridgeParamField(isGetter = true, keyPath = "trendingSource", required = false)
    String getTrendingSource();
}
