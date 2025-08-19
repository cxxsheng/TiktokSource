package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0cEj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1008300cEj extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "extraRequestParam", required = false)
    String getExtraRequestParam();

    @XBridgeParamField(isGetter = true, keyPath = "feedPartlyRefresh", required = false)
    Boolean getFeedPartlyRefresh();

    @XBridgeParamField(isGetter = true, keyPath = "refreshAction", required = true)
    Number getRefreshAction();

    @XBridgeParamField(isGetter = true, keyPath = "refreshPageType", required = false)
    Number getRefreshPageType();

    @XBridgeParamField(isGetter = true, keyPath = "refreshResourceType", primitiveClassType = Number.class, required = false)
    List<Number> getRefreshResourceType();

    @XBridgeParamField(isGetter = true, keyPath = "refreshScene", required = false)
    String getRefreshScene();
}
