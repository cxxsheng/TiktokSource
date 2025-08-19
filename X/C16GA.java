package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.16GA, reason: invalid class name */
/* loaded from: classes38.dex */
public interface C16GA extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "commentList", primitiveClassType = String.class, required = true)
    List<String> getCommentList();

    @XBridgeParamField(isGetter = true, keyPath = "hasMore", required = true)
    boolean getHasMore();

    @XBridgeParamField(isGetter = true, keyPath = "loadMore", required = false)
    String getLoadMore();

    @XBridgeParamField(isGetter = true, keyPath = "lynxUrl", required = true)
    String getLynxUrl();

    @XBridgeParamField(isGetter = true, keyPath = "preloadThreshold", required = false)
    Number getPreloadThreshold();

    @XBridgeParamField(isGetter = true, keyPath = "selectedMaterialIndex", required = true)
    Number getSelectedMaterialIndex();

    @XBridgeParamField(isGetter = true, keyPath = "selectedRateId", required = true)
    String getSelectedRateId();
}
