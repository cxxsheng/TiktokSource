package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0h4Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1194110h4Q extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "commentModel", required = true)
    Map<String, Object> getCommentModel();

    @XBridgeParamField(isGetter = true, keyPath = "searchId", required = true)
    String getSearchId();
}
